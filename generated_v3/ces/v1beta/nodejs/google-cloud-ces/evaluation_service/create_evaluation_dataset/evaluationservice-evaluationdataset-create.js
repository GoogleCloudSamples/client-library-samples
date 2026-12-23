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

// [START ces_v1beta_evaluationservice_evaluationdataset_create]
'use strict';

const {v1beta} = require('@google-cloud/ces');
const {status} = require('@grpc/grpc-js');

const client = new v1beta.EvaluationServiceClient();

/**
 * Creates an evaluation dataset for a CES app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the CES app is located (for example, 'us').
 * @param {string} appId - The ID of the existing CES app (for example, 'example-app-id').
 * @param {string} evaluationDatasetId - The client-specified ID for the evaluation dataset.
 */
async function createEvaluationDataset(projectId, locationId, appId, evaluationDatasetId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/apps/${appId}`;
    const evaluationDataset = {
      displayName: 'Example Evaluation Dataset',
    };

    const request = {
      parent,
      evaluationDatasetId,
      evaluationDataset,
    };

    const [response] = await client.createEvaluationDataset(request);
    console.log(`Created evaluation dataset: ${response.name}`);
    console.log(`Display Name: ${response.displayName}`);
    if (response.createTime && response.createTime.seconds !== undefined) {
      const createdAt = new Date(Number(response.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${createdAt}`);
    }
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: evaluation dataset '${evaluationDatasetId}' already exists in project '${projectId}', location '${locationId}', app '${appId}': ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: parent app '${appId}' not found in project '${projectId}', location '${locationId}': ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid arguments for evaluation dataset '${evaluationDatasetId}' in project '${projectId}', location '${locationId}', app '${appId}': ${err.message}`);
    } else {
      console.error(`error: failed to create evaluation dataset '${evaluationDatasetId}' in project '${projectId}', location '${locationId}', app '${appId}': ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createEvaluationDataset };
// [END ces_v1beta_evaluationservice_evaluationdataset_create]