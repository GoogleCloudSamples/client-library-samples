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

# [START containeranalysis_v1_grafeas_occurrence_update]
import sys

import google.api_core.exceptions
from google.cloud.devtools import containeranalysis_v1
from google.protobuf import field_mask_pb2
from grafeas import grafeas_v1

client = containeranalysis_v1.ContainerAnalysisClient().get_grafeas_client()


def update_occurrence(project_id: str, occurrence_id: str) -> None:
    """Updates an existing occurrence with a new remediation value.

    Args:
        project_id: The Google Cloud project ID hosting the occurrence.
        occurrence_id: The server-generated ID of the occurrence (for example,
          '1234-5678-90ab-cdef').
    """
    name = f"projects/{project_id}/occurrences/{occurrence_id}"
    update_mask = field_mask_pb2.FieldMask(paths=["remediation"])

    try:
        existing = client.get_occurrence(name=name)
        occurrence = grafeas_v1.Occurrence(
            resource_uri=existing.resource_uri,
            note_name=existing.note_name,
            remediation="Apply security patch v2.0",
        )
        response = client.update_occurrence(
            name=name,
            occurrence=occurrence,
            update_mask=update_mask,
        )
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Note Name: {response.note_name}")
        print(f"Remediation: {response.remediation}")
        print(f"Resource URI: {response.resource_uri}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update occurrence {occurrence_id} in project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END containeranalysis_v1_grafeas_occurrence_update]