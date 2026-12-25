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

# [START datalineage_v1_lineage_process_open_lineage_run_event]
import datetime
import sys
import uuid

import google.api_core.exceptions
from google.cloud import datacatalog_lineage_v1
from google.protobuf import struct_pb2

client = datacatalog_lineage_v1.LineageClient()


def process_open_lineage_run_event(project_id: str, location_id: str) -> None:
    """Process an OpenLineage run event to record lineage data.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the lineage resource.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    run_id = str(uuid.uuid4())

    open_lineage = struct_pb2.Struct()
    open_lineage.update(
        {
            "eventType": "START",
            "eventTime": datetime.datetime.now(datetime.timezone.utc).isoformat(),
            "run": {"runId": run_id},
            "job": {
                "namespace": "example-namespace",
                "name": "example-job",
            },
            "producer": "https://github.com/OpenLineage/OpenLineage/blob/v1-0-0/client",
            "schemaURL": "https://openlineage.io/spec/1-0-5/OpenLineage.json#/$defs/RunEvent",
        }
    )

    request = datacatalog_lineage_v1.ProcessOpenLineageRunEventRequest(
        parent=parent,
        open_lineage=open_lineage,
    )

    try:
        response = client.process_open_lineage_run_event(request=request)
        print(f"Processed OpenLineage run event for run ID: {run_id}")
        print(f"Lineage parent resource: {parent}")
    except google.api_core.exceptions.InvalidArgument as e:
        print(
            f"Error: Check that the event payload conforms to the OpenLineage specification: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ProcessOpenLineageRunEvent request failed for project {project_id} in location {location_id}: {e}",
            file=sys.stderr,
        )


# [END datalineage_v1_lineage_process_open_lineage_run_event]