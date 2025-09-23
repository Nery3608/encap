public class Rectangle {

        // fields
        private double length;
        private double width;
        private String id;
        private String units;

        // init block
        {
            int numId = (int) ((Math.random() * (9999 - 1000 + 1)) + 1000);
            id = String.valueOf(numId);
        }

        // constructor overloads
        // signature Rectangle(double, double, String)
        public Rectangle(double length, double width, String units) {
            this.length = length;
            this.width = width;
            this.units = units;
        }

        // signature Rectangle(double, double)
        public Rectangle(double length, double width) {
            this.units = "units";
            this.length = length;
            this.width = width;
        }

        // signature Rectangle(double, String)
        public Rectangle(double sideLength, String units) {
            this(sideLength, sideLength, units);
        }

        // signature Rectangle()
        public Rectangle() {
            this.width = 1;
            this.length = 1;
            this.units = "units";
        }

        // methods.  me personally.  put my getters and setters first and then the other methods.
        public double getLength() {
            return length;
        }

        public void setLength(double length) {
            if (length > 0) {
                this.length = length;
            } else {
                System.out.println("Invalid length.  Length should be greater than 0.");
                System.out.println("Length not Set");
            }
        }

        public double getWidth() {
            return width;
        }

        public void setWidth(double width) {
            if (width > 0) {
                this.width = width;
            } else {
                System.out.println("Invalid width.  Width should be greater than 0.");
                System.out.println("Width not Set");
            }
        }

        public String getId() {
            return id;
        }


        public String getUnits() {
            return units;
        }

        public void setUnits(String units) {
            if (units != null && !units.isEmpty()) {
                this.units = units;
            } else {
                System.out.println("Invalid units.  Units shouldn't be empty or null");
                System.out.println("Units not Set");
            }
        }

        public double calculateArea() {
            return length * width;
        }

        public double calculatePerimeter() {
            return 2 * length + 2* width;
        }

        public double calculateDiagonal() {
            return Math.sqrt(length * length + width * width);
        }


        public boolean isSquare() {
            return length == width;
        }


        public boolean isLargerThan(Rectangle other){
            double thisArea = calculateArea();
            double otherArea = other.calculateArea();
            return thisArea > otherArea;
        }

        // TODO: isSameSize()

        public boolean isSameSize() {
            double thisArea = calculateArea();
            double otherArea = calculateArea();
            return thisArea == otherArea;
        }

        // TODO: scale(factor).  scale width and height using factor.  Hint:  this.length *= factor

        public double scale(double factor) {
            this.length *= factor;
            this.width *= factor;
            return this.length;
        }

        // TODO: getInfo()

        public String getInfo() {
            return "Rectangle{width=" + width + ", length=" + length + ", id=" + id + ", units=" + units + "area=" + calculateArea() + "perimeter=" + calculatePerimeter() + "}";
        }


        @Override
        public String toString() {
            return "Rectangle{width=" + width + ", length=" + length + ", id=" + id + ", units=" + units + "}";
        }
    }

