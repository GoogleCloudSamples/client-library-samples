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

// [START netapp_v1_netapp_verify_kms_config]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');

const client = new NetAppClient();

/**
 * Verifies the reachability of a NetApp KMS config.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the KMS config.
 * @param {string} kmsConfigId - The identifier of the NetApp KMS config to verify.
 */
async function verifyKmsConfig(projectId, locationId, kmsConfigId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/kmsConfigs/${kmsConfigId}`;

    const [response] = await client.verifyKmsConfig({
      name,
    });

    console.log(`Verified KMS config: ${name}`);
    console.log(`Healthy: ${response.healthy}`);
    if (response.healthError) {
      console.log(`Health status detail: ${response.healthError}`);
    }
    if (response.instructions) {
      console.log(`Instructions: ${response.instructions}`);
    }
  } catch (err) {
    console.error(
      `error: Failed to verify KMS config ${kmsConfigId} in project ${projectId} location ${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { verifyKmsConfig };
// [END netapp_v1_netapp_verify_kms_config]