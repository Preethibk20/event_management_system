import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api/events';

export const fetchAllEvents = async () => {
  const response = await axios.get(API_BASE_URL);
  return response.data;
};

export const fetchFilteredEvents = async (category) => {
  const response = await axios.get(`${API_BASE_URL}/filter`, {
    params: { category }
  });
  return response.data;
};
