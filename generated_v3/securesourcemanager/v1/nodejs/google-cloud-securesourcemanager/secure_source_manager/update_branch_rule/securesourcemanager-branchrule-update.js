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

// [START securesourcemanager_v1_securesourcemanager_branchrule_update]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');
const {status} = require('@grpc/grpc-js');

const client = new SecureSourceManagerClient({fallback: true});

/**
 * Updates a Secure Source Manager branch rule.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the instance and repository reside (for example, 'us-central1').
 * @param {string} repositoryId - The ID of the repository containing the branch rule.
 * @param {string} branchRuleId - The ID of the branch rule to update.
 */
async function updateBranchRule(projectId, locationId, repositoryId, branchRuleId) {
  try {
    const branchRule = {
      name: `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/branchRules/${branchRuleId}`,
      disabled: true,
    };
    const updateMask = {
      paths: ['disabled'],
    };

    const [operation] = await client.updateBranchRule({
      branchRule,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Updated branch rule: ${response.name}`);
    console.log(`Disabled status: ${response.disabled}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Branch rule not found (project=${projectId}, location=${locationId}, repository=${repositoryId}, branchRule=${branchRuleId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, repository=${repositoryId}, branchRule=${branchRuleId}): ${err.message}`);
    } else if (err.code !== undefined) {
      console.error(`error: Google API error [${err.code}] (project=${projectId}, location=${locationId}, repository=${repositoryId}, branchRule=${branchRuleId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateBranchRule };
// [END securesourcemanager_v1_securesourcemanager_branchrule_update]