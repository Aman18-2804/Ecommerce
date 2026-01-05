import React, { useState } from 'react';
import axios from 'axios';

const FileUploader = () => {
    const [file, setFile] = useState(null);
    const [folderName, setFolderName] = useState("");

    const handleUpload = async () => {
        const formData = new FormData();
        formData.append("file", file);
        const res = await axios.post("/api/files/upload", formData);
        alert(res.data);
    };

    const handleCreateFolder = async () => {
        const res = await axios.post("/api/files/create-folder?folderName=" + folderName);
        alert(res.data);
    };

    return (
        <div>
            <input type="file" onChange={e => setFile(e.target.files[0])} />
            <button onClick={handleUpload}>Upload</button>
            <br /><br />
            <input type="text" placeholder="Folder Name" value={folderName} onChange={e => setFolderName(e.target.value)} />
            <button onClick={handleCreateFolder}>Create Folder</button>
        </div>
    );
};

export default FileUploader;