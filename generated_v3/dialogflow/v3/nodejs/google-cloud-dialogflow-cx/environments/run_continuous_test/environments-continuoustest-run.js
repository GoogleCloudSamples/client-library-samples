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

'use strict';

// [START dialogflow_v3_environments_run_continuous_test]

const {EnvironmentsClient} = require('@google-cloud/dialogflow-cx');
const {status} = require('@grpc/grpc-js');

/**
 * Runs continuous tests on a Dialogflow CX environment.
 *
 * @param {string} projectId The Google Cloud project ID.
 * @param {string} locationId The Google Cloud region where the Dialogflow CX agent is located.
 * @param {string} agentId The server-generated ID of the Dialogflow CX agent.
 * @param {string} environmentId The server-generated ID of the Dialogflow CX environment.
 */
async function runContinuousTest(projectId, locationId, agentId, environmentId) {
  try {
    const client = new EnvironmentsClient({
      apiEndpoint:
        locationId === 'global'
          ? 'dialogflow.googleapis.com'
          : `${locationId}-dialogflow.googleapis.com`,
    });

    const environment = `projects/${projectId}/locations/${locationId}/agents/${agentId}/environments/${environmentId}`;

    // RunContinuousTest is a long-running operation; initiate the request.
    const [operation] = await client.runContinuousTest({
      environment,
    });

    // Wait for the operation to complete.
    const [response] = await operation.promise();

    if (response.continuousTestResult) {
      console.log(`Continuous test completed: ${response.continuousTestResult.name}`);
      console.log(`Test result: ${response.continuousTestResult.result}`);
    } else {
      console.log('Continuous test operation completed successfully.');
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the environment exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `Error: Verify that the environment has test cases configured and is ready for continuous testing: ${err.message}`
      );
    } else {
      console.error(
        `Error: RunContinuousTest failed for environment ${environmentId} in agent ${agentId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dialogflow_v3_environments_run_continuous_test]

module.exports = { runContinuousTest };