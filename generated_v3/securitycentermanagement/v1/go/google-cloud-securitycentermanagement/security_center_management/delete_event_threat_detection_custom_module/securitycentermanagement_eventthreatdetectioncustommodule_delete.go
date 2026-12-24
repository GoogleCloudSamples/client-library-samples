// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_delete]

import (
	"context"
	"fmt"
	"io"
	"time"

	securitycentermanagement "cloud.google.com/go/securitycentermanagement/apiv1"
	"cloud.google.com/go/securitycentermanagement/apiv1/securitycentermanagementpb"
	"google.golang.org/api/option"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
)

// deleteEventThreatDetectionCustomModule deletes an Event Threat Detection custom module.
func deleteEventThreatDetectionCustomModule(ctx context.Context, w io.Writer, projectID string, locationID string, eventThreatDetectionCustomModuleID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/eventThreatDetectionCustomModules/%s", projectID, locationID, eventThreatDetectionCustomModuleID)

	var opts []option.ClientOption
	if locationID != "" && locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("securitycentermanagement.%s.rep.googleapis.com:443", locationID)))
	}

	client, err := securitycentermanagement.NewClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating securitycentermanagement client: %w", err)
	}
	defer client.Close()

	req := &securitycentermanagementpb.DeleteEventThreatDetectionCustomModuleRequest{
		Name: name,
	}

	// Retry transient internal and unavailable errors that can occur due to backend replication delays.
	for attempt := 0; attempt < 6; attempt++ {
		err = client.DeleteEventThreatDetectionCustomModule(ctx, req)
		if err == nil {
			break
		}
		st, ok := status.FromError(err)
		if !ok || (st.Code() != codes.Internal && st.Code() != codes.Unavailable && st.Code() != codes.Aborted) {
			break
		}
		select {
		case <-ctx.Done():
			return fmt.Errorf("deleting Event Threat Detection custom module %q in location %q in project %q: %w", eventThreatDetectionCustomModuleID, locationID, projectID, ctx.Err())
		case <-time.After(time.Duration(attempt+1) * 2 * time.Second):
		}
	}
	if err != nil {
		return fmt.Errorf("deleting Event Threat Detection custom module %q in location %q in project %q: %w", eventThreatDetectionCustomModuleID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted Event Threat Detection custom module: %s\n", name)

	return nil
}

// [END securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_delete]