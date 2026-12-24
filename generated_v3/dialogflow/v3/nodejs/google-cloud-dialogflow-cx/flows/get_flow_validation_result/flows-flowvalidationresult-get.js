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

// [START dialogflow_v3_flows_flowvalidationresult_get]
'use strict';

const {FlowsClient} = require('@google-cloud/dialogflow-cx');

/**
 * Retrieves the validation result of a Dialogflow CX flow.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} agentId - The ID of the Dialogflow CX agent.
 * @param {string} flowId - The ID of the flow to retrieve validation results for.
 */
async function getFlowValidationResult(projectId, locationId, agentId, flowId) {
  const clientOptions =
    locationId && locationId !== 'global'
      ? {apiEndpoint: `${locationId}-dialogflow.googleapis.com`}
      : {};
  const client = new FlowsClient(clientOptions);

  try {
    const name = `projects/${projectId}/locations/${locationId}/agents/${agentId}/flows/${flowId}/validationResult`;

    const [response] = await client.getFlowValidationResult({name});

    console.log(`Flow validation result resource name: ${response.name}`);
    const messages = response.validationMessages || [];
    console.log(`Validation messages count: ${messages.length}`);
    for (const message of messages) {
      console.log(`- Severity: ${message.severity}, Detail: ${message.detail}`);
    }
  } catch (err) {
    console.error(
      `error: failed to get flow validation result (projectId=${projectId}, locationId=${locationId}, agentId=${agentId}, flowId=${flowId}, code=${err.code}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { getFlowValidationResult };
// [END dialogflow_v3_flows_flowvalidationresult_get]