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

// [START securesourcemanager_v1_securesourcemanager_branchrules_list]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');
const {status} = require('@grpc/grpc-js');

/**
 * Lists branch rules in a Secure Source Manager repository.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the repository is located.
 * @param {string} repositoryId - The ID of the Secure Source Manager repository.
 */
async function listBranchRules(projectId, locationId, repositoryId) {
  const client = new SecureSourceManagerClient({
    apiEndpoint: `securesourcemanager.${locationId}.rep.googleapis.com`,
  });

  try {
    const parent = client.repositoryPath(projectId, locationId, repositoryId);
    const request = {
      parent,
    };

    const [branchRules] = await client.listBranchRules(request);
    for (const rule of branchRules) {
      console.log(`Branch rule: ${rule.name}`);
      if (rule.createTime) {
        console.log(`  Create time: ${rule.createTime.seconds}`);
      }
      console.log(`  Disabled: ${rule.disabled}`);
      console.log(`  Include pattern: ${rule.includePattern}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: repository not found (projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied (projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}): ${err.message}`);
    } else if (err.code !== undefined) {
      console.error(`error: Google API error [${err.code}] (projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}): ${err.message}`);
    } else {
      console.error(`error: unexpected failure (projectId=${projectId}, locationId=${locationId}, repositoryId=${repositoryId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listBranchRules };
// [END securesourcemanager_v1_securesourcemanager_branchrules_list]