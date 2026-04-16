package kuaför;

	class calisan extends kisi {
		public String uzmanlik;
		
		public calisan(String ad, String uzmanlik) {
			super(ad);
			this.uzmanlik = uzmanlik;
		}
		

		@Override
		public String rolü() {
			return "calýsan";
		}
	}

