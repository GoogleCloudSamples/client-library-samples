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

// [START ces_v1_sessionservice_stream_run_session]
'use strict';

const {SessionServiceClient} = require('@google-cloud/ces');

const client = new SessionServiceClient({fallback: true});

/**
 * Streams a single-turn interaction with a CES agent within a session.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID where the CES app is deployed.
 * @param {string} appId - The ID of the CES app.
 * @param {string} sessionId - The caller-chosen identifier for the conversation session.
 */
async function streamRunSession(projectId, locationId, appId, sessionId) {
  try {
    const config = {
      session: `projects/${projectId}/locations/${locationId}/apps/${appId}/sessions/${sessionId}`,
      enableTextStreaming: true,
    };
    const inputs = [
      {
        text: 'Hello',
      },
    ];

    // Transmit session configuration and input query to initiate the stream
    const stream = client.streamRunSession({
      config,
      inputs,
    });

    // Consume streaming responses from the session interaction
    for await (const response of stream) {
      console.log('Stream response received:', JSON.stringify(response, null, 2));
    }
  } catch (err) {
    console.error(
      `error: streamRunSession failed for project=${projectId}, location=${locationId}, app=${appId}, session=${sessionId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { streamRunSession };
// [END ces_v1_sessionservice_stream_run_session]