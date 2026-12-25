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

// [START redis_v1_cloudrediscluster_clustercertificateauthority_get]
'use strict';

const {CloudRedisClusterClient} = require('@google-cloud/redis-cluster');

const client = new CloudRedisClusterClient();

/**
 * Gets the certificate authority of a Redis cluster.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} clusterId - The ID of an existing Redis cluster (for example, 'example-cluster-id')
 */
async function getClusterCertificateAuthority(projectId, locationId, clusterId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}/certificateAuthority`;
    const request = {
      name,
    };

    const [certificateAuthority] = await client.getClusterCertificateAuthority(request);
    console.log(`Certificate authority: ${certificateAuthority.name}`);
  } catch (err) {
    console.error(
      `error: failed to get certificate authority for project=${projectId} location=${locationId} cluster=${clusterId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { getClusterCertificateAuthority };
// [END redis_v1_cloudrediscluster_clustercertificateauthority_get]