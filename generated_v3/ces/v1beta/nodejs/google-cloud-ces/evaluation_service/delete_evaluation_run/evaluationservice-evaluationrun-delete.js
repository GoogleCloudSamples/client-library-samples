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

// [START ces_v1beta_evaluationservice_evaluationrun_delete]
'use strict';

const {EvaluationServiceClient} = require('@google-cloud/ces').v1beta;
const {status} = require('@grpc/grpc-js');

/**
 * Deletes a CES evaluation run.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region/location ID where the CES app is deployed.
 * @param {string} appId - The identifier of the CES app.
 * @param {string} evaluationRunId - The server-generated ID of the evaluation run to delete.
 */
async function deleteEvaluationRun(projectId, locationId, appId, evaluationRunId) {
  const client = new EvaluationServiceClient();

  try {
    const name = `projects/${projectId}/locations/${locationId}/apps/${appId}/evaluationRuns/${evaluationRunId}`;

    const [operation] = await client.deleteEvaluationRun({name});
    await operation.promise();

    console.log(`Deleted evaluation run: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `error: evaluation run not found (project=${projectId}, location=${locationId}, app=${appId}, evaluationRun=${evaluationRunId}): ${err.message}`,
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `error: invalid argument (project=${projectId}, location=${locationId}, app=${appId}, evaluationRun=${evaluationRunId}): ${err.message}`,
      );
    } else {
      console.error(
        `error: deleteEvaluationRun failed (project=${projectId}, location=${locationId}, app=${appId}, evaluationRun=${evaluationRunId}): ${err.message}`,
      );
    }
    throw err;
  }
}

module.exports = { deleteEvaluationRun };
// [END ces_v1beta_evaluationservice_evaluationrun_delete]