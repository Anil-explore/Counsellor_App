package in.anil.repostories;

import org.springframework.data.jpa.repository.JpaRepository;

import in.anil.entities.Counseller;

public interface CounsellerRepository extends JpaRepository<Counseller, Integer> {
		
		public Counseller findByEmailAndPassword(String email, String password);
		
		public Counseller findByCounsellerId(Integer cid);
}
