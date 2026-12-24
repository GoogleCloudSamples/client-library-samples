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

// [START netapp_v1_netapp_quotarule_delete]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');

const client = new NetAppClient();

/**
 * Delete a quota rule from a NetApp volume.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region) of the NetApp volume.
 * @param {string} volumeId - The ID of the parent NetApp volume.
 * @param {string} quotaRuleId - The caller-specified identifier of the quota rule to delete.
 */
async function deleteQuotaRule(projectId, locationId, volumeId, quotaRuleId) {
  try {
    const name = client.quotaRulePath(
      projectId,
      locationId,
      volumeId,
      quotaRuleId
    );

    // Initiate the long-running operation to delete the quota rule.
    const [operation] = await client.deleteQuotaRule({name});
    console.log(`Deletion initiated for quota rule: ${name}`);

    // Wait for the operation to complete.
    await operation.promise();
    console.log(`Successfully deleted quota rule: ${name}`);
  } catch (err) {
    console.error(
      `error: failed to delete quota rule ${quotaRuleId} in volume ${volumeId} (project=${projectId}, location=${locationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteQuotaRule };
// [END netapp_v1_netapp_quotarule_delete]