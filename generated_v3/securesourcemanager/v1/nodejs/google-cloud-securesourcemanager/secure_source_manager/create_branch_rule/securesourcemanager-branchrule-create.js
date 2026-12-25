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

// [START securesourcemanager_v1_securesourcemanager_branchrule_create]
'use strict';

const {SecureSourceManagerClient} = require('@google-cloud/securesourcemanager');

/**
 * Creates a branch rule in a Secure Source Manager repository.
 *
 * @param {string} branchRuleId - The unique ID for the branch rule to create.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region (for example, 'us-central1').
 * @param {string} repositoryId - The ID of the repository where the branch rule is created.
 */
async function createBranchRule(branchRuleId, projectId, locationId, repositoryId) {
  const client = new SecureSourceManagerClient({
    apiEndpoint: `securesourcemanager.${locationId}.rep.googleapis.com`,
  });

  try {
    const parent = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`;
    const branchRule = {
      includePattern: 'main',
      requirePullRequest: true,
      minimumApprovalsCount: 1,
    };

    const request = {
      parent,
      branchRuleId,
      branchRule,
    };

    // CreateBranchRule is a long-running operation; wait for resolution
    const [operation] = await client.createBranchRule(request);
    const [response] = await operation.promise();

    console.log(`Created branch rule: ${response.name}`);
    console.log(`Include pattern: ${response.includePattern}`);
    console.log(`Minimum approvals count: ${response.minimumApprovalsCount}`);
    console.log(`Require pull request: ${response.requirePullRequest}`);
  } catch (err) {
    console.error(
      `error: failed to create branch rule ${branchRuleId} in project ${projectId}, location ${locationId}, repository ${repositoryId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { createBranchRule };
// [END securesourcemanager_v1_securesourcemanager_branchrule_create]