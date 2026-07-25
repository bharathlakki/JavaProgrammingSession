import streamlit as st

course = st.selectbox(
    "Choose Course",
    ["Java", "Python", "React", "Angular"]
)

st.write("Selected:", course)