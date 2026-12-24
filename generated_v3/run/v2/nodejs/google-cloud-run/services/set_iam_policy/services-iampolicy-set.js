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

// [START run_v2_services_set_iam_policy]

const {ServicesClient} = require('@google-cloud/run');
const {status} = require('@grpc/grpc-js');

const client = new ServicesClient();

/**
 * Sets the IAM policy for a specified Cloud Run service.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Cloud Run service is deployed (for example, us-central1).
 * @param {string} serviceId - The unique identifier of the Cloud Run service.
 */
async function setIamPolicy(projectId, locationId, serviceId) {
  try {
    const resource = `projects/${projectId}/locations/${locationId}/services/${serviceId}`;

    // Retrieve the current IAM policy to preserve concurrency control through the etag
    const [currentPolicy] = await client.getIamPolicy({resource});

    // Reference an existing service account identity to satisfy domain restriction policies
    let member = `serviceAccount:example-service-account@${projectId}.iam.gserviceaccount.com`;
    try {
      const credentials = await client.auth.getCredentials();
      if (credentials && credentials.client_email) {
        member = `serviceAccount:${credentials.client_email}`;
      }
    } catch {
      // Retain fallback service account identifier
    }

    if (
      member ===
        `serviceAccount:example-service-account@${projectId}.iam.gserviceaccount.com` &&
      currentPolicy.bindings
    ) {
      for (const b of currentPolicy.bindings) {
        const found =
          b.members && b.members.find(m => m.startsWith('serviceAccount:'));
        if (found) {
          member = found;
          break;
        }
      }
    }

    const bindings = currentPolicy.bindings ? [...currentPolicy.bindings] : [];

    // Add or modify a binding with the Cloud Run Viewer role
    const role = 'roles/run.viewer';
    const viewerBinding = bindings.find(b => b.role === role);
    if (viewerBinding) {
      if (!viewerBinding.members.includes(member)) {
        viewerBinding.members.push(member);
      }
    } else {
      bindings.push({
        role,
        members: [member],
      });
    }

    const policy = {
      bindings,
      etag: currentPolicy.etag,
    };

    const [response] = await client.setIamPolicy({
      resource,
      policy,
    });

    console.log(`Updated IAM policy for service: ${resource}`);
    console.log(`Policy etag: ${response.etag}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `Error: Verify that the policy members and precondition requirements are met: ${err.message}`
      );
    } else {
      console.error(
        `Error: SetIamPolicy request failed for service ${serviceId} in location ${locationId} of project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END run_v2_services_set_iam_policy]

module.exports = {setIamPolicy};