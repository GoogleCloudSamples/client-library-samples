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

// [START iam_v3_policybindings_policybinding_create]
'use strict';

const {PolicyBindingsClient} = require('@google-cloud/iam').v3;

const client = new PolicyBindingsClient({fallback: true});

/**
 * Creates an IAM policy binding in the specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location ID (for example, 'global').
 * @param {string} policyBindingId - The caller-specified ID to use for the policy binding (for example, 'example-policy-binding').
 * @param {string} accessPolicyId - The ID of the access policy to bind (for example, 'example-access-policy').
 */
async function createPolicyBinding(
  projectId,
  locationId,
  policyBindingId,
  accessPolicyId
) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const policyBinding = {
      displayName: 'Example policy binding',
      target: {
        resource: `//cloudresourcemanager.googleapis.com/projects/${projectId}`,
      },
      policyKind: 'ACCESS',
      policy: `projects/${projectId}/locations/${locationId}/accessPolicies/${accessPolicyId}`,
    };

    // Initialize the long-running operation to create the policy binding
    const [operation] = await client.createPolicyBinding({
      parent,
      policyBindingId,
      policyBinding,
    });

    // Wait for the operation to complete
    const [response] = await operation.promise();
    const createTime = response.createTime
      ? new Date(Number(response.createTime.seconds) * 1000).toISOString()
      : 'N/A';

    console.log(`Created policy binding: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    console.log(`Creation Date: ${createTime}`);
    console.log(`Policy: ${response.policy}`);
    console.log(`Policy Kind: ${response.policyKind}`);
    console.log(`UID: ${response.uid}`);
  } catch (err) {
    console.error(
      `error: createPolicyBinding failed for project=${projectId}, location=${locationId}, policyBindingId=${policyBindingId}, accessPolicyId=${accessPolicyId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = {createPolicyBinding};
// [END iam_v3_policybindings_policybinding_create]
