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

// [START ces_v1beta_evaluationservice_evaluationdataset_get]
'use strict';

const {EvaluationServiceClient} = require('@google-cloud/ces').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new EvaluationServiceClient();

/**
 * Retrieves an evaluation dataset from a CES app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the CES app is located.
 * @param {string} appId - The identifier of the CES app.
 * @param {string} evaluationDatasetId - The identifier of the evaluation dataset to retrieve.
 */
async function getEvaluationDataset(projectId, locationId, appId, evaluationDatasetId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/apps/${appId}/evaluationDatasets/${evaluationDatasetId}`;

    // Retrieve the evaluation dataset resource.
    const [dataset] = await client.getEvaluationDataset({name});

    console.log(`Resource ID: ${dataset.name}`);
    console.log(`Display Name: ${dataset.displayName}`);
    if (dataset.createTime && dataset.createTime.seconds !== undefined) {
      const createdAt = new Date(Number(dataset.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${createdAt}`);
    }
    if (dataset.etag) {
      console.log(`Etag: ${dataset.etag}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Evaluation dataset not found (project=${projectId}, location=${locationId}, app=${appId}, evaluationDataset=${evaluationDatasetId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Access denied to evaluation dataset (project=${projectId}, location=${locationId}, app=${appId}, evaluationDataset=${evaluationDatasetId}): ${err.message}`);
    } else {
      console.error(`error: Failed to retrieve evaluation dataset (project=${projectId}, location=${locationId}, app=${appId}, evaluationDataset=${evaluationDatasetId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getEvaluationDataset };
// [END ces_v1beta_evaluationservice_evaluationdataset_get]