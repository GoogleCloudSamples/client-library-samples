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

// [START securesourcemanager_v1_securesourcemanager_branchrule_delete]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');
const {status} = require('@grpc/grpc-js');

/**
 * Deletes a branch rule from a Secure Source Manager repository.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location/region where the repository is located.
 * @param {string} repositoryId - The ID of the Secure Source Manager repository.
 * @param {string} branchRuleId - The ID of the branch rule to delete.
 */
async function deleteBranchRule(projectId, locationId, repositoryId, branchRuleId) {
  const client = new SecureSourceManagerClient({
    apiEndpoint: `securesourcemanager.${locationId}.rep.googleapis.com`,
  });

  try {
    const name = client.branchRulePath(
      projectId,
      locationId,
      repositoryId,
      branchRuleId
    );

    const [operation] = await client.deleteBranchRule({name});
    await operation.promise();

    console.log(`Deleted branch rule: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: branch rule not found (project=${projectId}, location=${locationId}, repository=${repositoryId}, branchRule=${branchRuleId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied deleting branch rule (project=${projectId}, location=${locationId}, repository=${repositoryId}, branchRule=${branchRuleId}): ${err.message}`);
    } else {
      console.error(`error: failed to delete branch rule (project=${projectId}, location=${locationId}, repository=${repositoryId}, branchRule=${branchRuleId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteBranchRule };
// [END securesourcemanager_v1_securesourcemanager_branchrule_delete]