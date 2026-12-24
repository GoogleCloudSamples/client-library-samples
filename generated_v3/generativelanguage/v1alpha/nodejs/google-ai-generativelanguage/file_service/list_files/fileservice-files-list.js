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

// [START generativelanguage_v1alpha_fileservice_files_list]

const {FileServiceClient} = require('@google-ai/generativelanguage');
const {status} = require('@grpc/grpc-js');

const client = new FileServiceClient();

/**
 * Use the listFiles method
 *
 */
async function listFiles() {
  try {
    const request = {
      pageSize: 10,
    };
    const [files] = await client.listFiles(request);
    for (const file of files) {
      console.log(`File: ${file.name}`);
      console.log(`Display Name: ${file.displayName}`);
      console.log(`MIME Type: ${file.mimeType}`);
      console.log(`URI: ${file.uri}`);
    }
  } catch (err) {
    if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Verify that authentication credentials and access permissions are valid: ${err.message}`
      );
    } else {
      console.error(`Error: ListFiles request failed: ${err.message}`);
    }
  }
}

// [END generativelanguage_v1alpha_fileservice_files_list]

module.exports = { listFiles };