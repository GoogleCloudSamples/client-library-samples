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

// [START iam_v3_policybindings_policybinding_delete]
'use strict';

const {PolicyBindingsClient} = require('@google-cloud/iam').v3;
const {status} = require('@grpc/grpc-js');

const client = new PolicyBindingsClient({fallback: true});

/**
 * Deletes an IAM policy binding.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global').
 * @param {string} policyBindingId - The ID of the policy binding to delete (for example, 'example-policy-binding').
 */
async function deletePolicyBinding(projectId, locationId, policyBindingId) {
  const name = `projects/${projectId}/locations/${locationId}/policyBindings/${policyBindingId}`;

  try {
    // DeletePolicyBinding is a long-running operation; wait for it to complete.
    const [operation] = await client.deletePolicyBinding({name});
    await operation.promise();

    console.log(`Deleted policy binding: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Policy binding not found: ${name}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Precondition failed: ${err.message}`);
    } else {
      console.error(`Failed to delete policy binding: ${err.message}`);
    }
    throw err;
  }
}

module.exports = {deletePolicyBinding};
// [END iam_v3_policybindings_policybinding_delete]