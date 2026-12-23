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

// [START dlp_v2_dlpservice_infotypes_list]

const {DlpServiceClient} = require('@google-cloud/dlp');
const {status} = require('@grpc/grpc-js');

const client = new DlpServiceClient();

/**
 * Use the listInfoTypes method
 *
 * @param {string} locationId - The Google Cloud location for listing sensitive info types, such as 'global' or a regional identifier.
 */
async function listInfoTypes(locationId) {
  try {
    const parent = `locations/${locationId}`;
    const request = {
      parent,
    };

    const [response] = await client.listInfoTypes(request);
    const infoTypes = response.infoTypes || [];

    console.log(`Found ${infoTypes.length} info types for location: ${locationId}`);
    for (const infoType of infoTypes) {
      console.log(`InfoType: ${infoType.name} (${infoType.displayName})`);
    }
  } catch (err) {
    if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the location ID is valid: ${err.message}`
      );
      return;
    }
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: ListInfoTypes request failed for location ${locationId}: ${err.message}`
    );
  }
}

// [END dlp_v2_dlpservice_infotypes_list]

module.exports = { listInfoTypes };