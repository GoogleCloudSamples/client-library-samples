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

// [START netapp_v1_netapp_kmsconfig_get]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Retrieves details of a specific Cloud NetApp Volumes KMS config.
 *
 * @param {string} projectId - The Google Cloud project ID where the KMS config exists.
 * @param {string} locationId - The Google Cloud region where the KMS config is located (for example, 'us-central1').
 * @param {string} kmsConfigId - The identifier of the KMS config. Must contain only letters, numbers, and hyphens, starting with a letter, ending with a letter or number, and up to 63 characters.
 */
async function getKmsConfig(projectId, locationId, kmsConfigId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/kmsConfigs/${kmsConfigId}`;

    const [kmsConfig] = await client.getKmsConfig({
      name,
    });

    console.log(`KMS config name: ${kmsConfig.name}`);
    console.log(`Crypto key name: ${kmsConfig.cryptoKeyName}`);
    console.log(`State: ${kmsConfig.state}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: KMS config not found (projectId=${projectId}, locationId=${locationId}, kmsConfigId=${kmsConfigId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing KMS config (projectId=${projectId}, locationId=${locationId}, kmsConfigId=${kmsConfigId}): ${err.message}`);
    } else {
      console.error(`error: API error retrieving KMS config (projectId=${projectId}, locationId=${locationId}, kmsConfigId=${kmsConfigId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getKmsConfig };
// [END netapp_v1_netapp_kmsconfig_get]