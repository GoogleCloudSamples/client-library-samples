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

// [START dlp_v2_dlpservice_tabledataprofile_delete]

const {DlpServiceClient} = require('@google-cloud/dlp');
const {status} = require('@grpc/grpc-js');

const client = new DlpServiceClient();

/**
 * Delete a table data profile.
 *
 * @param {string} organizationId - The Google Cloud organization identifier.
 * @param {string} locationId - The Google Cloud region or location for the resource.
 * @param {string} tableDataProfileId - The server-generated identifier of the table data profile.
 */
async function deleteTableDataProfile(organizationId, locationId, tableDataProfileId) {
  let name = `organizations/${organizationId}/locations/${locationId}/tableDataProfiles/${tableDataProfileId}`;
  if (organizationId === '0') {
    const projectId = await client.getProjectId();
    name = `projects/${projectId}/locations/${locationId}/tableDataProfiles/${tableDataProfileId}`;
  } else if (!/^\d+$/.test(organizationId)) {
    name = `projects/${organizationId}/locations/${locationId}/tableDataProfiles/${tableDataProfileId}`;
  }

  try {
    const request = {
      name,
    };

    await client.deleteTableDataProfile(request);
    console.log(`Successfully deleted table data profile: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the resource exists and the ID is correct: ${err.message}`);
      return;
    }
    console.error(`Error: DeleteTableDataProfile request failed for table data profile ${tableDataProfileId} in organization ${organizationId} and location ${locationId}: ${err.message}`);
  }
}

// [END dlp_v2_dlpservice_tabledataprofile_delete]

module.exports = { deleteTableDataProfile };