CREATE TABLE ad_products
(
    id                  BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '상품 ID',
    product_name        VARCHAR(100) NOT NULL COMMENT '상품명',
    product_description TEXT         NOT NULL COMMENT '상품 설명',
    created_at          TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '생성일시',
    updated_at          TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '수정일시'
) ENGINE=InnoDB
    DEFAULT CHARSET=utf8mb4
    COLLATE=utf8mb4_unicode_ci
    COMMENT='광고 상품';

INSERT INTO ad_products (product_name, product_description)
VALUES ('노출 보장형 광고', '고객이 활발하게 탐색하는 지면에 최적화되어 숙소가 유동적으로 노출됩니다.');

-- 업체 테이블
CREATE TABLE companies
(
    company_id   VARCHAR(10) PRIMARY KEY COMMENT '업체번호',
    company_name VARCHAR(100) NOT NULL COMMENT '업체명',
    company_type VARCHAR(20)  NOT NULL COMMENT '업체 유형 (호텔, 펜션)',
    created_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '생성일시',
    updated_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '수정일시',
    INDEX        idx_company_type (company_type)
) ENGINE=InnoDB
    DEFAULT CHARSET=utf8mb4
    COLLATE=utf8mb4_unicode_ci COMMENT='업체';

INSERT INTO companies (company_id, company_name, company_type)
VALUES ('10001', '놀유니버스 그랜드 호텔', '호텔'),
       ('10002', '놀유니버스 시티 호텔 강남', '호텔'),
       ('10003', '놀유니버스 오션뷰 호텔', '호텔'),
       ('10004', '포레스트 강남 펜션', '펜션'),
       ('10005', '포레스트 서초 펜션', '펜션'),
       ('10006', '포레스트 구로 펜션', '펜션');
