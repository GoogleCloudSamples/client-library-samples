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

// [START composer_v1_environments_stop_airflow_command]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow');

/**
 * Stops an Airflow CLI command execution in a Cloud Composer environment.
 *
 * @param {string} projectId - The Google Cloud project ID where the Cloud Composer environment resides.
 * @param {string} locationId - The Google Cloud region where the Cloud Composer environment is located.
 * @param {string} environmentId - The resource ID of the Cloud Composer environment.
 * @param {string} executionId - The server-generated unique ID of the Airflow command execution to stop.
 * @param {string} pod - The name of the pod where the Airflow command is executing.
 * @param {string} podNamespace - The namespace of the pod where the Airflow command is executing.
 * @param {boolean} force - Whether to forcefully terminate execution or stop gracefully.
 */
async function stopAirflowCommand(
  projectId,
  locationId,
  environmentId,
  executionId,
  pod,
  podNamespace,
  force
) {
  // Airflow command operations require the regional API endpoint.
  const client = new EnvironmentsClient({
    apiEndpoint: `${locationId}-composer.googleapis.com`,
  });

  const environment = client.environmentPath(
    projectId,
    locationId,
    environmentId
  );
  const request = {
    environment,
    executionId,
    pod,
    podNamespace,
    force,
  };

  try {
    const [response] = await client.stopAirflowCommand(request);

    console.log(`Execution done: ${response.isDone}`);
    if (response.output && response.output.length > 0) {
      console.log(`Output: ${response.output.join('\n')}`);
    }
  } catch (err) {
    console.error(
      `error: failed to stop Airflow command ${executionId} in environment ${environmentId} (project=${projectId}, location=${locationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = {stopAirflowCommand};
// [END composer_v1_environments_stop_airflow_command]