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

// [START generativelanguage_v1alpha_fileservice_file_create]

const {FileServiceClient} = require('@google-ai/generativelanguage');
const {status} = require('@grpc/grpc-js');

const client = new FileServiceClient();

/**
 * Creates metadata for a file in the Generative Language API.
 */
async function createFile() {
  try {
    const file = {
      displayName: 'example-file',
    };

    const [response] = await client.createFile({file});
    console.log(`Created file: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the file identifier is unique: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the file metadata is properly formatted: ${err.message}`
      );
    } else {
      console.error(`Error: CreateFile request failed: ${err.message}`);
    }
  }
}

// [END generativelanguage_v1alpha_fileservice_file_create]

module.exports = { createFile };