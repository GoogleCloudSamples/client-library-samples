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

// [START netapp_v1_netapp_quotarules_list]
'use strict';

const {NetAppClient} = require('@google-cloud/netapp');
const {status} = require('@grpc/grpc-js');

const client = new NetAppClient();

/**
 * Lists quota rules for a Cloud NetApp Files volume.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the volume is located.
 * @param {string} volumeId - The ID of the NetApp volume to list quota rules for.
 */
async function listQuotaRules(projectId, locationId, volumeId) {
  const parent = `projects/${projectId}/locations/${locationId}/volumes/${volumeId}`;

  try {
    const request = {
      parent,
    };

    const [quotaRules] = await client.listQuotaRules(request);

    console.log(`Retrieved ${quotaRules.length} quota rule(s) for volume: ${volumeId}`);
    for (const rule of quotaRules) {
      console.log(`- Resource ID: ${rule.name}`);
      if (rule.createTime && rule.createTime.seconds) {
        const createdAt = new Date(Number(rule.createTime.seconds) * 1000).toISOString();
        console.log(`  Creation Date: ${createdAt}`);
      }
      console.log(`  Disk limit: ${rule.diskLimitMib} MiB`);
      console.log(`  Target: ${rule.target || 'default'}`);
      console.log(`  Type: ${rule.type}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: volume not found for project_id=${projectId}, location=${locationId}, volume_id=${volumeId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for project_id=${projectId}, location=${locationId}, volume_id=${volumeId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for project_id=${projectId}, location=${locationId}, volume_id=${volumeId}: ${err.message}`);
    } else {
      console.error(`error: failed to list quota rules for project_id=${projectId}, location=${locationId}, volume_id=${volumeId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listQuotaRules };
// [END netapp_v1_netapp_quotarules_list]