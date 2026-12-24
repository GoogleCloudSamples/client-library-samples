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

// [START livestream_v1_livestreamservice_dvrsession_get]
'use strict';

const {LivestreamServiceClient} = require('@google-cloud/livestream');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves a DVR session resource.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service and resources are located (for example, 'us-central1').
 * @param {string} channelId - The identifier of the parent Channel (for example, 'example-channel-id').
 * @param {string} dvrSessionId - The identifier of the DvrSession (for example, 'example-dvr-session-id').
 */
async function getDvrSession(projectId, locationId, channelId, dvrSessionId) {
  const livestreamServiceClient = new LivestreamServiceClient();

  const name = `projects/${projectId}/locations/${locationId}/channels/${channelId}/dvrSessions/${dvrSessionId}`;

  try {
    const [dvrSession] = await livestreamServiceClient.getDvrSession({
      name,
    });

    console.log(`Resource ID: ${dvrSession.name}`);
    if (dvrSession.createTime && dvrSession.createTime.seconds !== undefined) {
      const createDate = new Date(Number(dvrSession.createTime.seconds) * 1000).toISOString();
      console.log(`Create Time: ${createDate}`);
    }
    if (dvrSession.state !== undefined) {
      console.log(`State: ${dvrSession.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: DVR session not found: ${name} (project=${projectId}, location=${locationId}, channel=${channelId}, dvrSession=${dvrSessionId})`);
    } else {
      console.error(`error: failed to get DVR session ${name} (project=${projectId}, location=${locationId}, channel=${channelId}, dvrSession=${dvrSessionId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = {getDvrSession};
// [END livestream_v1_livestreamservice_dvrsession_get]