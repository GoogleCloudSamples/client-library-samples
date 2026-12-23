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

// [START dataproc_v1_sessioncontroller_sessions_list]
'use strict';

const {SessionControllerClient} = require('@google-cloud/dataproc');
const {status} = require('@grpc/grpc-js');

/**
 * Lists Dataproc sessions in a specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Dataproc region where the sessions reside.
 */
async function listSessions(projectId, locationId) {
  // Dataproc regional operations require configuring the regional endpoint.
  const client = new SessionControllerClient({
    apiEndpoint: `${locationId}-dataproc.googleapis.com`,
  });

  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [sessions] = await client.listSessions(request);

    for (const session of sessions) {
      console.log(`Session name: ${session.name}`);
      console.log(`Session state: ${session.state}`);
    }
  } catch (err) {
    if (
      err.code === status.NOT_FOUND ||
      err.code === status.PERMISSION_DENIED ||
      err.code === status.INVALID_ARGUMENT
    ) {
      console.error(
        `error: failed to list Dataproc sessions in project '${projectId}', location '${locationId}': ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { listSessions };
// [END dataproc_v1_sessioncontroller_sessions_list]