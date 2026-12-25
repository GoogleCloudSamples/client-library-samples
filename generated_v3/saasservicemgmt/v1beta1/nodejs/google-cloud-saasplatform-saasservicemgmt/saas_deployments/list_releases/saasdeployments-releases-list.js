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

// [START saasservicemgmt_v1beta1_saasdeployments_releases_list]
'use strict';

const {SaasDeploymentsClient} = require('@google-cloud/saasservicemgmt');
const {status} = require('@grpc/grpc-js');

const client = new SaasDeploymentsClient();

/**
 * Lists SaaS deployment releases in the specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region (for example, us-central1).
 */
async function listReleases(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [releases] = await client.listReleases(request);
    for (const release of releases) {
      const createTime = release.createTime && release.createTime.seconds
        ? new Date(Number(release.createTime.seconds) * 1000).toISOString()
        : '';
      if (createTime) {
        console.log(`Create Time: ${createTime}`);
      }
      console.log(`Resource Name: ${release.name}`);
      if (release.uid) {
        console.log(`UID: ${release.uid}`);
      }
      if (release.unitKind) {
        console.log(`Unit Kind: ${release.unitKind}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Parent resource not found in project ${projectId}, location ${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for project ${projectId}, location ${locationId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for project ${projectId}, location ${locationId}: ${err.message}`);
    } else {
      console.error(`error: Failed to list releases in project ${projectId}, location ${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listReleases };
// [END saasservicemgmt_v1beta1_saasdeployments_releases_list]