-- Users
MERGE INTO users (id, last_name, first_name, middle_name, phone, email, password_hash, role, created_at, enabled) KEY(id) VALUES
    ('11111111-1111-1111-1111-111111111111','Иванов','Алексей','Петрович','+7 900 000-00-01','admin@archive.local','$2b$12$sjd8XQbtgRSbvpcc.anjEuMZrFQToOFGbriPqa0F18Wvm5qwXUWmW','ADMIN',now(),true);
MERGE INTO users (id, last_name, first_name, middle_name, phone, email, password_hash, role, created_at, enabled) KEY(id) VALUES
    ('11111111-1111-1111-1111-111111111112','Петров','Сергей','Ильич','+7 900 000-00-02','archivist1@archive.local','$2b$12$sjd8XQbtgRSbvpcc.anjEuMZrFQToOFGbriPqa0F18Wvm5qwXUWmW','ARCHIVIST',now(),true);
MERGE INTO users (id, last_name, first_name, middle_name, phone, email, password_hash, role, created_at, enabled) KEY(id) VALUES
    ('11111111-1111-1111-1111-111111111113','Сидорова','Елена','Георгиевна','+7 900 000-00-03','archivist2@archive.local','$2b$12$sjd8XQbtgRSbvpcc.anjEuMZrFQToOFGbriPqa0F18Wvm5qwXUWmW','ARCHIVIST',now(),true);
MERGE INTO users (id, last_name, first_name, middle_name, phone, email, password_hash, role, created_at, enabled) KEY(id) VALUES
    ('11111111-1111-1111-1111-111111111114','Кузнецов','Дмитрий','Александрович','+7 900 000-00-04','user1@archive.local','$2b$12$sjd8XQbtgRSbvpcc.anjEuMZrFQToOFGbriPqa0F18Wvm5qwXUWmW','USER',now(),true);
MERGE INTO users (id, last_name, first_name, middle_name, phone, email, password_hash, role, created_at, enabled) KEY(id) VALUES
    ('11111111-1111-1111-1111-111111111115','Орлова','Мария','Васильевна','+7 900 000-00-05','user2@archive.local','$2b$12$sjd8XQbtgRSbvpcc.anjEuMZrFQToOFGbriPqa0F18Wvm5qwXUWmW','USER',now(),true);
MERGE INTO users (id, last_name, first_name, middle_name, phone, email, password_hash, role, created_at, enabled) KEY(id) VALUES
    ('11111111-1111-1111-1111-111111111116','Морозов','Андрей','Викторович','+7 900 000-00-06','user3@archive.local','$2b$12$sjd8XQbtgRSbvpcc.anjEuMZrFQToOFGbriPqa0F18Wvm5qwXUWmW','USER',now(),true);
MERGE INTO users (id, last_name, first_name, middle_name, phone, email, password_hash, role, created_at, enabled) KEY(id) VALUES
    ('11111111-1111-1111-1111-111111111117','Жукова','Ольга','Игоревна','+7 900 000-00-07','user4@archive.local','$2b$12$sjd8XQbtgRSbvpcc.anjEuMZrFQToOFGbriPqa0F18Wvm5qwXUWmW','USER',now(),true);
MERGE INTO users (id, last_name, first_name, middle_name, phone, email, password_hash, role, created_at, enabled) KEY(id) VALUES
    ('11111111-1111-1111-1111-111111111118','Смирнов','Антон','Владимирович','+7 900 000-00-08','user5@archive.local','$2b$12$sjd8XQbtgRSbvpcc.anjEuMZrFQToOFGbriPqa0F18Wvm5qwXUWmW','USER',now(),true);
MERGE INTO users (id, last_name, first_name, middle_name, phone, email, password_hash, role, created_at, enabled) KEY(id) VALUES
    ('11111111-1111-1111-1111-111111111119','Громова','Ирина','Олеговна','+7 900 000-00-09','user6@archive.local','$2b$12$sjd8XQbtgRSbvpcc.anjEuMZrFQToOFGbriPqa0F18Wvm5qwXUWmW','USER',now(),true);
MERGE INTO users (id, last_name, first_name, middle_name, phone, email, password_hash, role, created_at, enabled) KEY(id) VALUES
    ('11111111-1111-1111-1111-111111111120','Фролов','Николай','Егорович','+7 900 000-00-10','user7@archive.local','$2b$12$sjd8XQbtgRSbvpcc.anjEuMZrFQToOFGbriPqa0F18Wvm5qwXUWmW','USER',now(),true);

-- Case files
MERGE INTO case_files (id, organization, title, case_number, start_date, end_date, storage_location, created_at, updated_at) KEY(id) VALUES
    ('20000000-0000-0000-0000-000000000001','Министерство культуры','Переписка по реставрации','MK-01','2023-01-10','2023-03-01','Фонд 1, опись 1',now(),now());
MERGE INTO case_files (id, organization, title, case_number, start_date, end_date, storage_location, created_at, updated_at) KEY(id) VALUES
    ('20000000-0000-0000-0000-000000000002','Министерство культуры','Запросы по выставкам','MK-02','2023-02-01','2023-04-15','Фонд 1, опись 2',now(),now());
MERGE INTO case_files (id, organization, title, case_number, start_date, end_date, storage_location, created_at, updated_at) KEY(id) VALUES
    ('20000000-0000-0000-0000-000000000003','Министерство обороны','Демонтаж складов','MO-11','2022-05-01','2022-07-15','Фонд 2, опись 3',now(),now());
MERGE INTO case_files (id, organization, title, case_number, start_date, end_date, storage_location, created_at, updated_at) KEY(id) VALUES
    ('20000000-0000-0000-0000-000000000004','Министерство обороны','Отчеты по учениям','MO-12','2022-08-01','2022-10-30','Фонд 2, опись 4',now(),now());
MERGE INTO case_files (id, organization, title, case_number, start_date, end_date, storage_location, created_at, updated_at) KEY(id) VALUES
    ('20000000-0000-0000-0000-000000000005','МИД','Договоры о сотрудничестве','MD-05','2021-02-10','2021-06-20','Фонд 3, опись 1',now(),now());
MERGE INTO case_files (id, organization, title, case_number, start_date, end_date, storage_location, created_at, updated_at) KEY(id) VALUES
    ('20000000-0000-0000-0000-000000000006','МИД','Переписка с посольствами','MD-06','2021-07-01','2021-09-15','Фонд 3, опись 2',now(),now());
MERGE INTO case_files (id, organization, title, case_number, start_date, end_date, storage_location, created_at, updated_at) KEY(id) VALUES
    ('20000000-0000-0000-0000-000000000007','Росархив','Оцифровка фондов','RA-10','2020-03-01','2020-08-30','Фонд 4, опись 1',now(),now());
MERGE INTO case_files (id, organization, title, case_number, start_date, end_date, storage_location, created_at, updated_at) KEY(id) VALUES
    ('20000000-0000-0000-0000-000000000008','Росархив','Отчеты о проверках','RA-11','2020-09-01','2021-01-15','Фонд 4, опись 2',now(),now());
MERGE INTO case_files (id, organization, title, case_number, start_date, end_date, storage_location, created_at, updated_at) KEY(id) VALUES
    ('20000000-0000-0000-0000-000000000009','Нац.библиотека','Каталогизация рукописей','NB-01','2019-02-01','2019-06-10','Фонд 5, опись 1',now(),now());
MERGE INTO case_files (id, organization, title, case_number, start_date, end_date, storage_location, created_at, updated_at) KEY(id) VALUES
    ('20000000-0000-0000-0000-000000000010','Нац.библиотека','Оцифровка газет','NB-02','2019-07-05','2019-11-30','Фонд 5, опись 2',now(),now());
MERGE INTO case_files (id, organization, title, case_number, start_date, end_date, storage_location, created_at, updated_at) KEY(id) VALUES
    ('20000000-0000-0000-0000-000000000011','Госархив','Запросы граждан','GA-01','2024-01-01','2024-02-15','Фонд 6, опись 1',now(),now());
MERGE INTO case_files (id, organization, title, case_number, start_date, end_date, storage_location, created_at, updated_at) KEY(id) VALUES
    ('20000000-0000-0000-0000-000000000012','Госархив','Передача фондов','GA-02','2024-03-01','2024-04-30','Фонд 6, опись 2',now(),now());
MERGE INTO case_files (id, organization, title, case_number, start_date, end_date, storage_location, created_at, updated_at) KEY(id) VALUES
    ('20000000-0000-0000-0000-000000000013','Госархив','Контракты на хранение','GA-03','2024-05-01','2024-06-20','Фонд 6, опись 3',now(),now());
MERGE INTO case_files (id, organization, title, case_number, start_date, end_date, storage_location, created_at, updated_at) KEY(id) VALUES
    ('20000000-0000-0000-0000-000000000014','Министерство транспорта','Реконструкция вокзалов','MT-01','2022-01-01','2022-04-30','Фонд 7, опись 1',now(),now());
MERGE INTO case_files (id, organization, title, case_number, start_date, end_date, storage_location, created_at, updated_at) KEY(id) VALUES
    ('20000000-0000-0000-0000-000000000015','Министерство транспорта','Закупки техники','MT-02','2022-05-10','2022-07-15','Фонд 7, опись 2',now(),now());
MERGE INTO case_files (id, organization, title, case_number, start_date, end_date, storage_location, created_at, updated_at) KEY(id) VALUES
    ('20000000-0000-0000-0000-000000000016','Министерство здравоохранения','Обновление поликлиник','MZ-01','2023-03-01','2023-08-31','Фонд 8, опись 1',now(),now());
MERGE INTO case_files (id, organization, title, case_number, start_date, end_date, storage_location, created_at, updated_at) KEY(id) VALUES
    ('20000000-0000-0000-0000-000000000017','Министерство здравоохранения','Отчеты по вакцинации','MZ-02','2021-01-15','2021-04-30','Фонд 8, опись 2',now(),now());
MERGE INTO case_files (id, organization, title, case_number, start_date, end_date, storage_location, created_at, updated_at) KEY(id) VALUES
    ('20000000-0000-0000-0000-000000000018','Министерство образования','Пилотные школы','MO-ED-01','2020-02-01','2020-05-30','Фонд 9, опись 1',now(),now());
MERGE INTO case_files (id, organization, title, case_number, start_date, end_date, storage_location, created_at, updated_at) KEY(id) VALUES
    ('20000000-0000-0000-0000-000000000019','Министерство образования','Университетские гранты','MO-ED-02','2020-06-01','2020-09-15','Фонд 9, опись 2',now(),now());
MERGE INTO case_files (id, organization, title, case_number, start_date, end_date, storage_location, created_at, updated_at) KEY(id) VALUES
    ('20000000-0000-0000-0000-000000000020','МЧС','Учения по ликвидации ЧС','MCHS-01','2022-09-01','2022-12-31','Фонд 10, опись 1',now(),now());

-- Documents
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000001','Министерство культуры','Запрос','О реставрации залов','2023-01-05','МК/12');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000002','Министерство культуры','Отчет','О ходе реставрации','2023-02-10','МК/45');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000003','Министерство культуры','Приказ','Об организации выставки','2023-03-01','МК/77');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000004','Министерство обороны','Отчет','О демонтаже складов','2022-05-20','МО/11');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000005','Министерство обороны','Запрос','О поставках материалов','2022-06-01','МО/15');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000006','Министерство обороны','Отчет','О проведении учений','2022-09-15','МО/30');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000007','Министерство обороны','Приказ','О смене командования','2022-10-01','МО/40');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000008','МИД','Договор','О культурном обмене','2021-03-15','МИД/50');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000009','МИД','Записка','О визите делегации','2021-04-01','МИД/52');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000010','МИД','Отчет','О переговорах','2021-05-10','МИД/60');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000011','Росархив','Отчет','Оцифровка фонда 1','2020-04-10','РА/01');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000012','Росархив','Запрос','О проверке филиалов','2020-06-15','РА/15');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000013','Росархив','Отчет','Итоги проверки','2020-11-20','РА/30');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000014','Нац.библиотека','Отчет','Оцифровка рукописей','2019-03-12','НБ/01');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000015','Нац.библиотека','Запрос','О передаче газет','2019-08-10','НБ/10');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000016','Нац.библиотека','Отчет','Каталогизация завершена','2019-10-05','НБ/20');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000017','Госархив','Запрос','Справки гражданам','2024-01-05','ГА/01');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000018','Госархив','Отчет','Передача фонда 8','2024-03-15','ГА/10');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000019','Госархив','Контракт','Хранение документов','2024-05-20','ГА/15');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000020','Минтранс','Запрос','О реконструкции вокзалов','2022-01-15','МТ/01');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000021','Минтранс','Отчет','О выполнении работ','2022-03-30','МТ/10');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000022','Минтранс','Запрос','О закупке техники','2022-05-20','МТ/20');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000023','Минтранс','Отчет','Закупки завершены','2022-07-10','МТ/30');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000024','Минздрав','Отчет','Обновление поликлиник','2023-04-10','МЗ/05');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000025','Минздрав','Запрос','О поставке оборудования','2023-05-15','МЗ/10');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000026','Минздрав','Отчет','О вакцинации населения','2021-02-10','МЗ/20');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000027','Минздрав','Инструкция','По вакцинации','2021-03-05','МЗ/25');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000028','Минобр','Запрос','О пилотных школах','2020-02-15','МОБР/01');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000029','Минобр','Отчет','О ходе пилота','2020-04-01','МОБР/05');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000030','Минобр','Запрос','О грантах','2020-06-10','МОБР/10');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000031','Минобр','Отчет','О распределении грантов','2020-08-20','МОБР/15');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000032','МЧС','Запрос','О планах учений','2022-09-05','МЧС/01');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000033','МЧС','Отчет','Учения проведены','2022-11-01','МЧС/10');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000034','МЧС','Инструкция','Действия при ЧС','2022-10-10','МЧС/07');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000035','Минтранс','Письмо','О подготовке персонала','2022-02-05','МТ/05');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000036','МИД','Информация','О международной выставке','2021-08-01','МИД/70');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000037','Нац.библиотека','Запрос','О передаче редких книг','2019-05-01','НБ/05');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000038','Госархив','Отчет','Цифровизация фонда 10','2024-04-01','ГА/12');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000039','Минздрав','Письмо','Информирование нселения','2021-01-20','МЗ/12');
MERGE INTO documents (id, sender, doc_type, subject, document_date, outgoing_number) KEY(id) VALUES
    ('30000000-0000-0000-0000-000000000040','Минобр','Отчет','Итоги учебного года','2020-09-01','МОБР/20');

-- Document cards
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000001','IN-001','2023-01-12',12,'В деле MK-01','20000000-0000-0000-0000-000000000001','30000000-0000-0000-0000-000000000001');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000002','IN-002','2023-02-18',18,'В деле MK-01','20000000-0000-0000-0000-000000000001','30000000-0000-0000-0000-000000000002');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000003','IN-003','2023-03-05',7,'В деле MK-02','20000000-0000-0000-0000-000000000002','30000000-0000-0000-0000-000000000003');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000004','IN-004','2022-05-25',15,'В деле MO-11','20000000-0000-0000-0000-000000000003','30000000-0000-0000-0000-000000000004');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000005','IN-005','2022-06-05',10,'В деле MO-11','20000000-0000-0000-0000-000000000003','30000000-0000-0000-0000-000000000005');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000006','IN-006','2022-09-20',20,'В деле MO-12','20000000-0000-0000-0000-000000000004','30000000-0000-0000-0000-000000000006');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000007','IN-007','2022-10-02',5,'В деле MO-12','20000000-0000-0000-0000-000000000004','30000000-0000-0000-0000-000000000007');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000008','IN-008','2021-03-20',25,'В деле MD-05','20000000-0000-0000-0000-000000000005','30000000-0000-0000-0000-000000000008');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000009','IN-009','2021-04-05',9,'В деле MD-05','20000000-0000-0000-0000-000000000005','30000000-0000-0000-0000-000000000009');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000010','IN-010','2021-05-20',14,'В деле MD-05','20000000-0000-0000-0000-000000000005','30000000-0000-0000-0000-000000000010');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000011','IN-011','2020-04-20',11,'В деле RA-10','20000000-0000-0000-0000-000000000007','30000000-0000-0000-0000-000000000011');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000012','IN-012','2020-06-20',16,'В деле RA-10','20000000-0000-0000-0000-000000000007','30000000-0000-0000-0000-000000000012');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000013','IN-013','2020-12-01',8,'В деле RA-11','20000000-0000-0000-0000-000000000008','30000000-0000-0000-0000-000000000013');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000014','IN-014','2019-03-20',10,'В деле NB-01','20000000-0000-0000-0000-000000000009','30000000-0000-0000-0000-000000000014');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000015','IN-015','2019-09-01',6,'В деле NB-02','20000000-0000-0000-0000-000000000010','30000000-0000-0000-0000-000000000015');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000016','IN-016','2019-10-15',9,'В деле NB-02','20000000-0000-0000-0000-000000000010','30000000-0000-0000-0000-000000000016');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000017','IN-017','2024-01-10',22,'В деле GA-01','20000000-0000-0000-0000-000000000011','30000000-0000-0000-0000-000000000017');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000018','IN-018','2024-03-20',13,'В деле GA-02','20000000-0000-0000-0000-000000000012','30000000-0000-0000-0000-000000000018');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000019','IN-019','2024-05-22',15,'В деле GA-03','20000000-0000-0000-0000-000000000013','30000000-0000-0000-0000-000000000019');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000020','IN-020','2022-01-20',12,'В деле MT-01','20000000-0000-0000-0000-000000000014','30000000-0000-0000-0000-000000000020');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000021','IN-021','2022-03-05',7,'В деле MT-01','20000000-0000-0000-0000-000000000014','30000000-0000-0000-0000-000000000021');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000022','IN-022','2022-05-25',18,'В деле MT-02','20000000-0000-0000-0000-000000000015','30000000-0000-0000-0000-000000000022');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000023','IN-023','2022-07-12',9,'В деле MT-02','20000000-0000-0000-0000-000000000015','30000000-0000-0000-0000-000000000023');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000024','IN-024','2023-04-15',14,'В деле MZ-01','20000000-0000-0000-0000-000000000016','30000000-0000-0000-0000-000000000024');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000025','IN-025','2023-05-25',11,'В деле MZ-01','20000000-0000-0000-0000-000000000016','30000000-0000-0000-0000-000000000025');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000026','IN-026','2021-02-15',17,'В деле MZ-02','20000000-0000-0000-0000-000000000017','30000000-0000-0000-0000-000000000026');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000027','IN-027','2021-03-10',8,'В деле MZ-02','20000000-0000-0000-0000-000000000017','30000000-0000-0000-0000-000000000027');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000028','IN-028','2020-02-20',10,'В деле MO-ED-01','20000000-0000-0000-0000-000000000018','30000000-0000-0000-0000-000000000028');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000029','IN-029','2020-04-10',9,'В деле MO-ED-01','20000000-0000-0000-0000-000000000018','30000000-0000-0000-0000-000000000029');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000030','IN-030','2020-06-20',6,'В деле MO-ED-02','20000000-0000-0000-0000-000000000019','30000000-0000-0000-0000-000000000030');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000031','IN-031','2020-08-25',8,'В деле MO-ED-02','20000000-0000-0000-0000-000000000019','30000000-0000-0000-0000-000000000031');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000032','IN-032','2022-09-15',13,'В деле MCHS-01','20000000-0000-0000-0000-000000000020','30000000-0000-0000-0000-000000000032');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000033','IN-033','2022-11-05',20,'В деле MCHS-01','20000000-0000-0000-0000-000000000020','30000000-0000-0000-0000-000000000033');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000034','IN-034','2022-10-12',5,'В деле MCHS-01','20000000-0000-0000-0000-000000000020','30000000-0000-0000-0000-000000000034');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000035','IN-035','2022-02-15',7,'В деле MT-01','20000000-0000-0000-0000-000000000014','30000000-0000-0000-0000-000000000035');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000036','IN-036','2021-08-10',9,'В деле MD-06','20000000-0000-0000-0000-000000000006','30000000-0000-0000-0000-000000000036');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000037','IN-037','2019-05-15',6,'В деле NB-01','20000000-0000-0000-0000-000000000009','30000000-0000-0000-0000-000000000037');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000038','IN-038','2024-04-05',14,'В деле GA-02','20000000-0000-0000-0000-000000000012','30000000-0000-0000-0000-000000000038');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000039','IN-039','2021-01-25',12,'В деле MZ-02','20000000-0000-0000-0000-000000000017','30000000-0000-0000-0000-000000000039');
MERGE INTO document_cards (id, incoming_number, registration_date, pages_count, status, case_file_id, document_id) KEY(id) VALUES
    ('40000000-0000-0000-0000-000000000040','IN-040','2020-09-10',11,'В деле MO-ED-02','20000000-0000-0000-0000-000000000019','30000000-0000-0000-0000-000000000040');
