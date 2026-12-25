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

// [START ces_v1beta_evaluationservice_evaluationruns_list]
'use strict';

const {EvaluationServiceClient} = require('@google-cloud/ces').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new EvaluationServiceClient();

/**
 * Lists evaluation runs for a Customer Engagement Suite app.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'us-central1').
 * @param {string} appId - The ID of the CES App to list evaluation runs from.
 */
async function listEvaluationRuns(projectId, locationId, appId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/apps/${appId}`;
    const request = {
      parent,
    };

    const [evaluationRuns] = await client.listEvaluationRuns(request);
    console.log(`Found ${evaluationRuns.length} evaluation run(s) in ${parent}.`);
    for (const run of evaluationRuns) {
      console.log(`Evaluation run: ${run.name}`);
      console.log(`State: ${run.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for project=${projectId} location=${locationId} app=${appId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for project=${projectId} location=${locationId} app=${appId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for project=${projectId} location=${locationId} app=${appId}: ${err.message}`);
    } else {
      console.error(`error: failed to list evaluation runs for project=${projectId} location=${locationId} app=${appId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listEvaluationRuns };
// [END ces_v1beta_evaluationservice_evaluationruns_list]