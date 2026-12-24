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

// [START generativelanguage_v1beta_fileservice_file_create]

const {FileServiceClient} = require('@google-ai/generativelanguage');
const {status} = require('@grpc/grpc-js');

const client = new FileServiceClient();

/**
 * Use the createFile method
 *
 * @param {string} fileId - The client-assigned identifier for the File. Can contain up to 40 lowercase alphanumeric characters or dashes, and cannot start or end with a dash.
 */
async function createFile(fileId) {
  try {
    const file = {
      name: `files/${fileId}`,
      displayName: 'Sample File',
    };

    const [response] = await client.createFile({file});
    console.log(`Created file: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Specify a unique identifier that does not already exist: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the identifier matches the required naming format: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateFile request failed for file ${fileId}: ${err.message}`
      );
    }
  }
}

// [END generativelanguage_v1beta_fileservice_file_create]

module.exports = { createFile };