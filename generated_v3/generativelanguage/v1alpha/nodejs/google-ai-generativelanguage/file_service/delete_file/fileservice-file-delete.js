/**
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

'use strict';

// [START generativelanguage_v1alpha_fileservice_file_delete]

const {FileServiceClient} = require('@google-ai/generativelanguage');
const {status} = require('@grpc/grpc-js');

const client = new FileServiceClient();

/**
 * Use the deleteFile method
 *
 * @param {string} fileId - The server-generated identifier of the file to delete, obtained from an existing file resource (such as from a file upload or list operation).
 */
async function deleteFile(fileId) {
  try {
    const name = `files/${fileId}`;
    await client.deleteFile({name});
    console.log(`Deleted file: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: DeleteFile request failed for file ${fileId}: ${err.message}`
    );
  }
}

// [END generativelanguage_v1alpha_fileservice_file_delete]

module.exports = { deleteFile };