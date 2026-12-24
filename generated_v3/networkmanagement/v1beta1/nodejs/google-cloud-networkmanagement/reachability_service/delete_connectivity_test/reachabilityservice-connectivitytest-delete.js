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

// [START networkmanagement_v1beta1_reachabilityservice_connectivitytest_delete]
'use strict';

const {ReachabilityServiceClient} = require('@google-cloud/network-management');
const {status} = require('@grpc/grpc-js');

const client = new ReachabilityServiceClient();

/**
 * Deletes a Connectivity Test.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} testId - The identifier of the Connectivity Test to delete (for example, 'example-test-id').
 */
async function deleteConnectivityTest(projectId, testId) {
  try {
    const name = `projects/${projectId}/locations/global/connectivityTests/${testId}`;
    const [operation] = await client.deleteConnectivityTest({name});

    console.log(`Deletion operation initiated for: ${name}`);
    await operation.promise();
    console.log(`Successfully deleted connectivity test: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Connectivity test not found (projectId=${projectId}, testId=${testId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied deleting connectivity test (projectId=${projectId}, testId=${testId}): ${err.message}`);
    } else {
      console.error(`error: Failed to delete connectivity test (projectId=${projectId}, testId=${testId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteConnectivityTest };
// [END networkmanagement_v1beta1_reachabilityservice_connectivitytest_delete]