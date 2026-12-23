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

// [START discoveryengine_v1beta_evaluationservice_evaluations_list]

const {EvaluationServiceClient} = require('@google-cloud/discoveryengine').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new EvaluationServiceClient();

/**
 * Lists evaluations in a specified location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location where the service is located (for example, 'global').
 */
async function listEvaluations(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [evaluations] = await client.listEvaluations(request);
    for (const evaluation of evaluations) {
      console.log(`Evaluation: ${evaluation.name}`);
    }
    if (!evaluations || evaluations.length === 0) {
      console.log('No evaluations found.');
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the parent location resource exists and the ID is correct: ${err.message}`);
    } else {
      console.error(`Error: ListEvaluations request failed for location ${locationId} in project ${projectId}: ${err.message}`);
    }
  }
}

// [END discoveryengine_v1beta_evaluationservice_evaluations_list]

module.exports = { listEvaluations };