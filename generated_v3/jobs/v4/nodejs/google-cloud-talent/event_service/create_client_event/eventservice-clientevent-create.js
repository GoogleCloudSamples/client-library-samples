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

// [START jobs_v4_eventservice_clientevent_create]

const crypto = require('crypto');
const {EventServiceClient} = require('@google-cloud/talent');
const {status} = require('@grpc/grpc-js');

const client = new EventServiceClient();

/**
 * Creates a client event for tracking user interactions with a job.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} tenantId - The tenant ID (for example, 'example-tenant-id')
 * @param {string} jobId - The job ID associated with the event (for example, 'example-job-id')
 */
async function createClientEvent(projectId, tenantId, jobId) {
  try {
    const parent = `projects/${projectId}/tenants/${tenantId}`;
    const clientEvent = {
      requestId: crypto.randomUUID(),
      eventId: crypto.randomUUID(),
      createTime: {
        seconds: Math.floor(Date.now() / 1000),
        nanos: 0,
      },
      jobEvent: {
        type: 'VIEW',
        jobs: [`projects/${projectId}/tenants/${tenantId}/jobs/${jobId}`],
      },
    };

    const [response] = await client.createClientEvent({
      parent,
      clientEvent,
    });

    console.log(`Created client event with ID: ${response.eventId}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the tenant and job exist and the IDs are correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the event parameters and resource IDs are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateClientEvent request failed for job ${jobId} in tenant ${tenantId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END jobs_v4_eventservice_clientevent_create]

module.exports = { createClientEvent };