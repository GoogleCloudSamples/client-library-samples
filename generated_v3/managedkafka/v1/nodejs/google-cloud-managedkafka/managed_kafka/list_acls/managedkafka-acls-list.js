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

// [START managedkafka_v1_managedkafka_acls_list]
'use strict';

const {ManagedKafkaClient} = require('@google-cloud/managedkafka');
const {status} = require('@grpc/grpc-js');

const client = new ManagedKafkaClient();

/**
 * Lists Apache Kafka Access Control Lists (ACLs) in a cluster.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the Kafka cluster is deployed (for example, 'us-central1').
 * @param {string} clusterId - The caller-chosen ID of an existing Apache Kafka cluster (for example, 'example-cluster').
 */
async function listAcls(projectId, locationId, clusterId) {
  const parent = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;

  try {
    const [acls] = await client.listAcls({
      parent,
    });

    for (const acl of acls) {
      console.log(`ACL: ${acl.name}`);
      console.log(`  Pattern Type: ${acl.patternType}`);
      console.log(`  Resource Name: ${acl.resourceName}`);
      console.log(`  Resource Type: ${acl.resourceType}`);
      for (const entry of acl.aclEntries || []) {
        console.log(`  Entry: ${entry.principal} ${entry.permissionType} ${entry.operation} (host: ${entry.host})`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: cluster not found for project=${projectId} location=${locationId} cluster=${clusterId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for project=${projectId} location=${locationId} cluster=${clusterId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for project=${projectId} location=${locationId} cluster=${clusterId}: ${err.message}`);
    } else {
      console.error(`error: listAcls failed for project=${projectId} location=${locationId} cluster=${clusterId} (code=${err.code}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listAcls };
// [END managedkafka_v1_managedkafka_acls_list]