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

// [START dialogflow_v3beta1_environments_run_continuous_test]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/dialogflow-cx').v3beta1;

/**
 * Executes continuous tests for the specified Dialogflow CX environment.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - ID of the Agent (for example, 'example-agent-id')
 * @param {string} environmentId - ID of the Environment (for example, 'example-environment-id')
 */
async function runContinuousTest(projectId, locationId, agentId, environmentId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new EnvironmentsClient(clientOptions);

  try {
    const environment = `projects/${projectId}/locations/${locationId}/agents/${agentId}/environments/${environmentId}`;

    const request = {
      environment,
    };

    // RunContinuousTest is a long-running operation; initiate the test run
    const [operation] = await client.runContinuousTest(request);
    console.log(`Continuous test operation started: ${operation.name}`);

    // Wait for the long-running operation to complete
    const [response] = await operation.promise();
    console.log(`Continuous test completed: ${response.continuousTestResult?.name}`);
    console.log(`Result: ${response.continuousTestResult?.result}`);
  } catch (err) {
    console.error(
      `error: runContinuousTest failed (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, environmentId=${environmentId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { runContinuousTest };
// [END dialogflow_v3beta1_environments_run_continuous_test]