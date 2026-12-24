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

// [START oracledatabase_v1_oracledatabase_exascaledbstoragevault_create]

const {OracleDatabaseClient} = require('@google-cloud/oracledatabase');
const {status} = require('@grpc/grpc-js');

/**
 * Creates an Exascale DB storage vault.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Oracle ExascaleDbStorageVault is created.
 * @param {string} exascaleDbStorageVaultId - Caller-chosen ID for the new ExascaleDbStorageVault (for example, 'sample-vault-1').
 */
async function createExascaleDbStorageVault(projectId, locationId, exascaleDbStorageVaultId) {
  const client = new OracleDatabaseClient();

  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const exascaleDbStorageDetails = {
      totalSizeGbs: 300,
    };
    const exascaleDbStorageVault = {
      displayName: 'samplevault1',
      properties: {
        exascaleDbStorageDetails,
      },
    };

    const request = {
      parent,
      exascaleDbStorageVaultId,
      exascaleDbStorageVault,
    };

    const [operation] = await client.createExascaleDbStorageVault(request);
    const [response] = await operation.promise();

    console.log(`Created Exascale DB storage vault: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Choose a different storage vault ID and retry the request: ${err.message}`
      );
    } else if (err.message && err.message.includes('marketplace order')) {
      console.log(
        `Marketplace order required for Exascale DB storage vault provisioning: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateExascaleDbStorageVault request failed for vault ${exascaleDbStorageVaultId} in location ${locationId} for project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END oracledatabase_v1_oracledatabase_exascaledbstoragevault_create]

module.exports = { createExascaleDbStorageVault };