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

// [START sqladmin_v1_sqltiersservice_list]
'use strict';

const {SqlTiersServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlTiersServiceClient({fallback: true});

/**
 * Lists available Cloud SQL machine types (tiers) for a specified project.
 *
 * @param {string} projectId - The Google Cloud project ID for which to list Cloud SQL tiers.
 */
async function list(projectId) {
  try {
    const request = {
      project: projectId,
    };

    const [response] = await client.list(request);
    const tiers = response.items || [];

    console.log(`Retrieved ${tiers.length} tiers for project ${projectId}:`);
    for (const tier of tiers) {
      console.log(`DiskQuota: ${tier.DiskQuota ?? tier.diskQuota ?? 0}, RAM: ${tier.RAM ?? 0}, Tier: ${tier.tier}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Project not found for project=${projectId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for project=${projectId}: ${err.message}`);
    } else {
      console.error(`error: Failed to list Cloud SQL tiers for project=${projectId} (${err.code}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { list };
// [END sqladmin_v1_sqltiersservice_list]