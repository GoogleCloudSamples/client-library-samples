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

// [START netapp_v1_netapp_quotarule_update]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');

const client = new NetAppClient();

/**
 * Updates the description of an existing NetApp quota rule.
 *
 * @param {string} projectId - Google Cloud project ID.
 * @param {string} locationId - Google Cloud region of the NetApp volume.
 * @param {string} volumeId - NetApp volume ID containing the quota rule.
 * @param {string} quotaRuleId - Identifier of the quota rule to update.
 */
async function updateQuotaRule(projectId, locationId, volumeId, quotaRuleId) {
  try {
    const quotaRule = {
      name: `projects/${projectId}/locations/${locationId}/volumes/${volumeId}/quotaRules/${quotaRuleId}`,
      description: 'Updated quota rule description',
    };
    const updateMask = {
      paths: ['description'],
    };

    const [operation] = await client.updateQuotaRule({
      quotaRule,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Resource ID: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      const createDate = new Date(Number(response.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${createDate}`);
    }
    console.log(`Description: ${response.description}`);
    console.log(`Disk Limit (MiB): ${response.diskLimitMib}`);
    console.log(`State: ${response.state}`);
  } catch (err) {
    console.error(
      `error: failed to update quota rule (project=${projectId}, location=${locationId}, volume=${volumeId}, quotaRule=${quotaRuleId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateQuotaRule };
// [END netapp_v1_netapp_quotarule_update]