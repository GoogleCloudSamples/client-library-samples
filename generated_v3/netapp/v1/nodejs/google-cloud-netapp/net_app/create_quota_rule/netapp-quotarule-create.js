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

// [START netapp_v1_netapp_quotarule_create]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Creates a quota rule for a NetApp volume.
 *
 * @param {string} quotaRuleId - The caller-chosen ID for the quota rule. Must contain only letters, numbers, underscores, and hyphens, starting with a letter or underscore, up to 63 characters.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the volume is located (for example, 'us-central1').
 * @param {string} volumeId - The identifier of the existing NetApp volume to which the quota rule applies.
 */
async function createQuotaRule(quotaRuleId, projectId, locationId, volumeId) {
  try {
    const quotaRule = {
      type: 'DEFAULT_USER_QUOTA',
      diskLimitMib: 100,
    };
    const parent = `projects/${projectId}/locations/${locationId}/volumes/${volumeId}`;

    // Initiates the creation of the quota rule via a long-running operation
    const [operation] = await client.createQuotaRule({
      parent,
      quotaRuleId,
      quotaRule,
    });

    // Waits for the long-running operation to complete
    const [response] = await operation.promise();

    console.log(`Created quota rule: ${response.name}`);
    return response;
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: quota rule ${quotaRuleId} already exists in project=${projectId} location=${locationId} volume=${volumeId}: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: target resource not found in project=${projectId} location=${locationId} volume=${volumeId} quotaRule=${quotaRuleId}: ${err.message}`);
    } else {
      console.error(`error: failed to create quota rule in project=${projectId} location=${locationId} volume=${volumeId} quotaRule=${quotaRuleId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createQuotaRule };
// [END netapp_v1_netapp_quotarule_create]