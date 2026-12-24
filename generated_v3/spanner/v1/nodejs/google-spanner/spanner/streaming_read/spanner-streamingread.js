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

// [START spanner_v1_spanner_streaming_read]
'use strict';

const {SpannerClient} = require('@google-cloud/spanner-api');
const {status} = require('@grpc/grpc-js');

const client = new SpannerClient();

/**
 * Use the streamingRead method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The Cloud Spanner instance ID.
 * @param {string} databaseId - The Cloud Spanner database ID.
 * @param {string} sessionId - The server-generated Cloud Spanner session ID.
 */
async function streamingRead(projectId, instanceId, databaseId, sessionId) {
  try {
    const session = `projects/${projectId}/instances/${instanceId}/databases/${databaseId}/sessions/${sessionId}`;
    const keySet = {
      all: true,
    };
    const columns = ['SingerId', 'AlbumTitle'];
    const table = 'Singers';

    const request = {
      session,
      table,
      columns,
      keySet,
    };

    const stream = client.streamingRead(request);

    for await (const response of stream) {
      console.log(`Received partial result set with ${response.values ? response.values.length : 0} values.`);
    }

    console.log('Finished streaming read.');
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: streamingRead not found (projectId=${projectId}, instanceId=${instanceId}, databaseId=${databaseId}, sessionId=${sessionId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: streamingRead invalid argument (projectId=${projectId}, instanceId=${instanceId}, databaseId=${databaseId}, sessionId=${sessionId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: streamingRead permission denied (projectId=${projectId}, instanceId=${instanceId}, databaseId=${databaseId}, sessionId=${sessionId}): ${err.message}`);
    } else if (err.code !== undefined) {
      console.error(`error: streamingRead RPC error [${err.code}] (projectId=${projectId}, instanceId=${instanceId}, databaseId=${databaseId}, sessionId=${sessionId}): ${err.message}`);
    } else {
      console.error(`error: streamingRead failed (projectId=${projectId}, instanceId=${instanceId}, databaseId=${databaseId}, sessionId=${sessionId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { streamingRead };
// [END spanner_v1_spanner_streaming_read]