import streamlit as st
st.title("Addition Calculator")
a=st.number_input("Enter First Number")
b=st.number_input("Enter Second Number")
if st.button("Add"):
    st.success(f"Result={a+b}")