# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START tpu_v2_tpu_queuedresource_create]
import sys

import google.api_core.exceptions
from google.cloud import tpu_v2
from google.protobuf import duration_pb2


def create_queued_resource(
    project_id: str, location_id: str, queued_resource_id: str
) -> None:
    """Creates a QueuedResource for Cloud TPU.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (zone or region) for the queued
            resource (for example, 'us-central1-a').
        queued_resource_id: The caller-specified identifier for the
            QueuedResource, conforming to '^[A-Za-z0-9_.~+%-]+$'.
    """
    client = tpu_v2.TpuClient()
    parent = f"projects/{project_id}/locations/{location_id}"

    node = tpu_v2.Node(
        accelerator_type="v5litepod-1",
        runtime_version="v2-alpha-tpuv5-lite",
    )
    node_spec = tpu_v2.QueuedResource.Tpu.NodeSpec(
        parent=parent,
        node_id=queued_resource_id,
        node=node,
    )
    queueing_policy = tpu_v2.QueuedResource.QueueingPolicy(
        valid_until_duration=duration_pb2.Duration(seconds=3600)
    )
    queued_resource = tpu_v2.QueuedResource(
        tpu=tpu_v2.QueuedResource.Tpu(node_spec=[node_spec]),
        queueing_policy=queueing_policy,
    )

    try:
        operation = client.create_queued_resource(
            parent=parent,
            queued_resource=queued_resource,
            queued_resource_id=queued_resource_id,
        )
        response = operation.result()
        print(f"Create Time: {response.create_time}")
        print(f"Queued Resource Name: {response.name}")
        print(f"State: {response.state.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create queued resource '{queued_resource_id}' "
            f"in project '{project_id}' location '{location_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END tpu_v2_tpu_queuedresource_create]