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

// [START securesourcemanager_v1_securesourcemanager_branchrule_get]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves a branch rule from a Secure Source Manager repository.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} repositoryId - ID of the Repository hosting the branch rule (for example, 'example-repo')
 * @param {string} branchRuleId - ID of the BranchRule to retrieve (for example, 'example-branch-rule')
 */
async function getBranchRule(projectId, locationId, repositoryId, branchRuleId) {
  const client = new SecureSourceManagerClient({
    apiEndpoint: `securesourcemanager.${locationId}.rep.googleapis.com`,
  });

  try {
    const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/branchRules/${branchRuleId}`;

    const [branchRule] = await client.getBranchRule({name});

    console.log(`Branch rule retrieved: ${branchRule.name}`);
    if (branchRule.createTime && branchRule.createTime.seconds !== undefined) {
      const createDate = new Date(Number(branchRule.createTime.seconds) * 1000).toISOString();
      console.log(`Create Time: ${createDate}`);
    }
    console.log(`Disabled: ${Boolean(branchRule.disabled)}`);
    if (branchRule.includePattern !== undefined) {
      console.log(`Include Pattern: ${branchRule.includePattern}`);
    }
    if (branchRule.uid !== undefined) {
      console.log(`UID: ${branchRule.uid}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: Branch rule not found (project=${projectId}, location=${locationId}, repository=${repositoryId}, branchRule=${branchRuleId}): ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `error: Permission denied (project=${projectId}, location=${locationId}, repository=${repositoryId}, branchRule=${branchRuleId}): ${err.message}`
      );
    } else {
      console.error(
        `error: Failed to retrieve branch rule (project=${projectId}, location=${locationId}, repository=${repositoryId}, branchRule=${branchRuleId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { getBranchRule };
// [END securesourcemanager_v1_securesourcemanager_branchrule_get]