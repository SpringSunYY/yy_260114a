package cn.iocoder.yudao.module.carbon.service.productEmission;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.antchain.controller.admin.deposit.vo.DepositCreateReqVO;
import cn.iocoder.yudao.module.antchain.service.chain.ChainService;
import cn.iocoder.yudao.module.carbon.controller.admin.productEmission.vo.ProductEmissionPageReqVO;
import cn.iocoder.yudao.module.carbon.controller.admin.productEmission.vo.ProductEmissionSaveReqVO;
import cn.iocoder.yudao.module.carbon.api.productEmission.vo.ProductEmissionApiReqVO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.CarbonEmissionDetailBaseDTO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.CarbonEmissionDetailDTO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.emissionDetail.EmissionDetailChainDTO;
import cn.iocoder.yudao.module.carbon.core.biz.dto.productEmission.ProductEmissionChainDTO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.emissionDetail.EmissionDetailDO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.productEmission.ProductEmissionDO;
import cn.iocoder.yudao.module.carbon.dal.dataobject.workshopEmission.WorkshopEmissionDO;
import cn.iocoder.yudao.module.carbon.dal.mysql.productEmission.ProductEmissionMapper;
import cn.iocoder.yudao.module.carbon.enums.CarbonEmissionSourceTypeEnum;
import cn.iocoder.yudao.module.carbon.enums.DepositBizTypeEnum;
import cn.iocoder.yudao.module.carbon.enums.DepositStatusEnum;
import cn.iocoder.yudao.module.carbon.enums.EmissionDataStatusEnum;
import cn.iocoder.yudao.module.carbon.service.emissionDetail.EmissionDetailService;
import com.alibaba.druid.filter.logging.Log4j2Filter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.carbon.enums.ErrorCodeConstants.PRODUCT_EMISSION_NOT_EXISTS;

/**
 * 产品碳排放数据 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
@Slf4j
public class ProductEmissionServiceImpl implements ProductEmissionService {

    @Resource
    private ProductEmissionMapper productEmissionMapper;

    @Resource
    private EmissionDetailService emissionDetailService;

    @Resource
    private ChainService chainService;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProductEmission(ProductEmissionSaveReqVO createReqVO) {
        log.info("创建产品碳排放数据，入参：{}", createReqVO);
        // 插入
        ProductEmissionDO productEmission = BeanUtils.toBean(createReqVO, ProductEmissionDO.class);
        if(productEmission.getDepositStatus() == null) {
            productEmission.setDepositStatus(DepositStatusEnum.PENDING.getCode());
        }
        if(productEmission.getDataStatus() == null) {
            productEmission.setDataStatus(EmissionDataStatusEnum.SUBMIT.getCode());
        }
        productEmissionMapper.insert(productEmission);
        log.info("创建产品碳排放数据成功。开始创建子表入参：{}", createReqVO.getEmissionDetails());
        // 更新子表
        emissionDetailService.createEmissionDetailList(initEmissionDetail(productEmission), createReqVO.getEmissionDetails());
        // 返回
        return productEmission.getId();
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createProductEmissionByApi(ProductEmissionApiReqVO createReqVO) {
        log.info("通过API创建产品碳排放数据，入参：{}", createReqVO);
        // 插入
        ProductEmissionDO productEmission = BeanUtils.toBean(createReqVO, ProductEmissionDO.class);
        if(productEmission.getReportDate() != null) {
            productEmission.setReportDate(LocalDateTime.now());
        }
        if(productEmission.getDepositStatus() == null) {
            productEmission.setDepositStatus(DepositStatusEnum.PENDING.getCode());
        }
        if(productEmission.getDataStatus() == null) {
            productEmission.setDataStatus(EmissionDataStatusEnum.SUBMIT.getCode());
        }
        productEmissionMapper.insert(productEmission);
        List<CarbonEmissionDetailDTO> detailDTOList = createReqVO.getEmissionDetails().stream().map(
                emissionDetail -> {
                    CarbonEmissionDetailDTO emissionDetailDTO = new CarbonEmissionDetailDTO();
                    BeanUtils.copyProperties(emissionDetail, emissionDetailDTO);
                    emissionDetailDTO.setSourceType(CarbonEmissionSourceTypeEnum.CARBON_EMISSION_SOURCE_TYPE_PRODUCT.getValue());
                    return emissionDetailDTO;
                }
        ).toList();
        log.info("通过API开始创建产品碳排放数据，出参：{}", detailDTOList);
        emissionDetailService.createEmissionDetailList(
                initEmissionDetail(productEmission), detailDTOList);
        log.info("通过API结束创建产品碳排放数据");
        // 返回
        return productEmission.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProductEmission(ProductEmissionSaveReqVO updateReqVO) {
        log.info("更新产品碳排放数据，入参：{}", updateReqVO);
        // 校验存在
        validateProductEmissionExists(updateReqVO.getId());
        // 更新
        ProductEmissionDO updateObj = BeanUtils.toBean(updateReqVO, ProductEmissionDO.class);
        productEmissionMapper.updateById(updateObj);
        log.info("更新产品碳排放数据成功。开始更新子表入参：{}", updateReqVO.getEmissionDetails());
        // 更新子表
        emissionDetailService.updateEmissionDetailList(
                initEmissionDetail(updateObj),
                updateReqVO.getEmissionDetails());
    }

    private static CarbonEmissionDetailBaseDTO initEmissionDetail(ProductEmissionDO emissionDO) {
        CarbonEmissionDetailBaseDTO emissionDetailDTO = new CarbonEmissionDetailBaseDTO();
        emissionDetailDTO.setSourceType(CarbonEmissionSourceTypeEnum.CARBON_EMISSION_SOURCE_TYPE_PRODUCT.getValue());
        emissionDetailDTO.setSourceId(emissionDO.getId());
        emissionDetailDTO.setSourceCode(emissionDO.getProductCode());
        emissionDetailDTO.setEnterpriseId(emissionDO.getEnterpriseId());
        emissionDetailDTO.setEnterpriseCode(emissionDO.getEnterpriseCode());
        emissionDetailDTO.setReportDate(emissionDO.getReportDate());
        emissionDetailDTO.setReportStartDate(emissionDO.getReportStartDate());
        emissionDetailDTO.setReportEndDate(emissionDO.getReportEndDate());
        emissionDetailDTO.setDataStatus(emissionDO.getDataStatus());
        emissionDetailDTO.setDepositStatus(emissionDO.getDepositStatus());
        emissionDetailDTO.setDepositRecordId(emissionDO.getDepositRecordId());
        return emissionDetailDTO;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProductEmission(Long id) {
        // 校验存在
        ProductEmissionDO productEmissionDO = validateProductEmissionExists(id);
        log.info("删除产品碳排放数据，入参：{}", productEmissionDO);
        // 删除
        productEmissionMapper.deleteById(id);
        log.info("删除产品碳排放数据成功。开始删除子表，productEmissionId：{}", id);
        //删除子表
        emissionDetailService.deleteEmissionDetailList(productEmissionDO.getId(), productEmissionDO.getProductCode(), CarbonEmissionSourceTypeEnum.CARBON_EMISSION_SOURCE_TYPE_PRODUCT.getValue());
    }

    @Override
    public void deleteProductEmissionListByIds(List<Long> ids) {
        log.info("删除产品碳排放数据列表，入参：{}", ids);
        for (Long id : ids) {
            ProductEmissionDO productEmissionDO = validateProductEmissionExists(id);
            emissionDetailService.deleteEmissionDetailList(productEmissionDO.getId(), productEmissionDO.getProductCode(), CarbonEmissionSourceTypeEnum.CARBON_EMISSION_SOURCE_TYPE_PRODUCT.getValue());
        }
        // 删除
        productEmissionMapper.deleteByIds(ids);
    }


    private ProductEmissionDO validateProductEmissionExists(Long id) {
        log.info("校验产品碳排放数据存在，id：{}", id);
        ProductEmissionDO productEmissionDO = productEmissionMapper.selectById(id);
        if (productEmissionDO == null) {
            throw exception(PRODUCT_EMISSION_NOT_EXISTS);
        }
        return productEmissionDO;
    }

    @Override
    public ProductEmissionDO getProductEmission(Long id) {
        log.info("获取产品碳排放数据，id：{}", id);
        return productEmissionMapper.selectById(id);
    }

    @Override
    public PageResult<ProductEmissionDO> getProductEmissionPage(ProductEmissionPageReqVO pageReqVO) {
        log.info("获取产品碳排放数据列表，页码：{}, 页大小：{}", pageReqVO.getPageNo(), pageReqVO.getPageSize());
        return productEmissionMapper.selectPage(pageReqVO);
    }


    @Override
    @Transactional
    public Long depositProductEmission(Long id) {
        log.info("存证产品碳排放数据，id：{}", id);
        DepositCreateReqVO createReqVO = new DepositCreateReqVO();
        ProductEmissionDO productEmissionDO = validateProductEmissionExists(id);
        List<EmissionDetailChainDTO> detailsDTOlist = new ArrayList<EmissionDetailChainDTO>();
        ProductEmissionChainDTO productEmissionChain = BeanUtils.toBean(productEmissionDO, ProductEmissionChainDTO.class);
        // 获取碳排放明细
        List<EmissionDetailDO> details = emissionDetailService.getEmissionDetailList(productEmissionDO.getId(), productEmissionDO.getProductCode(), CarbonEmissionSourceTypeEnum.CARBON_EMISSION_SOURCE_TYPE_PRODUCT.getValue());
        details.forEach(emissionDetailDO -> {
            EmissionDetailChainDTO emissionDetailDTO = BeanUtils.toBean(emissionDetailDO, EmissionDetailChainDTO.class);
            // 添加到存证内容WorkshopEmissionDO的details中
            detailsDTOlist.add(emissionDetailDTO);
        });
        productEmissionChain.setEmissionDetails(detailsDTOlist);
        createReqVO.setBizType(DepositBizTypeEnum.PRODUCT_EMISSION.getCode());
        log.info("开始创建存证信息，createReqVO: {}", createReqVO);

        createReqVO.setBizId(String.valueOf(productEmissionDO.getId()));
        createReqVO.setCreator(productEmissionDO.getCreator());
        // createReqVO.setTenantId(workshopEmissionDO.getTenantId());
        String content = JsonUtils.toJsonString(productEmissionChain);
        createReqVO.setContent(content);
        log.info("完成创建存证信息，createReqVO: {}", createReqVO);
        log.info("完成创建车间碳排信息查询: {}, content: {}", productEmissionChain, content);
        Long depositId = chainService.createDeposit(createReqVO);
        // 更新存证记录信息
        productEmissionDO.setDepositRecordId(depositId);
        productEmissionDO.setDepositStatus(DepositStatusEnum.PROCESSING.getCode());
        productEmissionMapper.updateById(productEmissionDO);
        return depositId;
    }

    @Override
    @Transactional
    public Integer batchDepositProductEmission() {
        // 查询所有depositStatus为0（待存证）的数据
        List<ProductEmissionDO> pendingDepositList = productEmissionMapper.selectListByDepositStatus(DepositStatusEnum.PENDING.getCode());
        
        int successCount = 0;
        for (ProductEmissionDO productEmissionDO : pendingDepositList) {
            try {
                // 对每条待存证数据执行存证操作
                depositProductEmission(productEmissionDO.getId());
                successCount++;
            } catch (Exception e) {
                log.error("批量存证产品碳排放数据失败，ID：{}", productEmissionDO.getId(), e);
                // 继续处理下一条数据
            }
        }
        
        return successCount;
    }

}
