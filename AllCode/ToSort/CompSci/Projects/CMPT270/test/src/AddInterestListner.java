class AddInterestListner implements ActionListener
{
    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        double rate= Double.parseDouble(rateField.getText());
        double interest = balance*rate/100;
        balance = balance +interest;
        resultArea.append(balance + "\n");
    }
}

    private void createButton(){
        button = new JButton("Add Interest");
        ActionListener listener = new AddInterestListner(){};
        button.addActionListener(listener);
    }
