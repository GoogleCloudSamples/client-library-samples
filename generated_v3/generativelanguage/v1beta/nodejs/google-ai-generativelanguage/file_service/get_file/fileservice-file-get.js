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

// [START generativelanguage_v1beta_fileservice_file_get]

const {FileServiceClient} = require('@google-ai/generativelanguage');
const {status} = require('@grpc/grpc-js');

const client = new FileServiceClient();

/**
 * Use the getFile method
 *
 * @param {string} fileId - The identifier of the file to retrieve. This is typically server-generated during file creation or upload, or caller-specified matching lowercase alphanumeric characters and dashes.
 */
async function getFile(fileId) {
  try {
    const name = `files/${fileId}`;
    const [file] = await client.getFile({name});

    console.log(`Retrieved file: ${file.name}`);
    console.log(`Display name: ${file.displayName}`);
    console.log(`MIME type: ${file.mimeType}`);
    console.log(`State: ${file.state}`);
    return file;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetFile request failed for file ${fileId}: ${err.message}`
      );
    }
  }
}

// [END generativelanguage_v1beta_fileservice_file_get]

module.exports = { getFile };