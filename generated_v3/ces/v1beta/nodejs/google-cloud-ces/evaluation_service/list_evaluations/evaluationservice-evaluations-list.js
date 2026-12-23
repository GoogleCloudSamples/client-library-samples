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

// [START ces_v1beta_evaluationservice_evaluations_list]
'use strict';

const {EvaluationServiceClient} = require('@google-cloud/ces').v1beta;

const client = new EvaluationServiceClient({fallback: true});

/**
 * Lists evaluations for a Customer Engagement Suite (CES) app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location ID (for example, 'global' or 'us-central1').
 * @param {string} appId - The ID of the CES app to list evaluations from.
 */
async function listEvaluations(projectId, locationId, appId) {
  const parent = `projects/${projectId}/locations/${locationId}/apps/${appId}`;

  const request = {
    parent,
  };

  try {
    const [evaluations] = await client.listEvaluations(request);
    for (const evaluation of evaluations) {
      const createTime = evaluation.createTime
        ? new Date(Number(evaluation.createTime.seconds) * 1000).toISOString()
        : 'N/A';
      console.log(`Resource ID: ${evaluation.name}`);
      console.log(`Display Name: ${evaluation.displayName}`);
      console.log(`Creation Date: ${createTime}`);
      console.log(`Invalid: ${Boolean(evaluation.invalid)}`);
    }
  } catch (err) {
    console.error(
      `error: failed to list evaluations for project=${projectId} location=${locationId} app=${appId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = {listEvaluations};
// [END ces_v1beta_evaluationservice_evaluations_list]