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

// [START appengine_v1_applications_repair_application]

import (
	"context"
	"fmt"
	"io"
	"time"

	appengine "cloud.google.com/go/appengine/apiv1"
	"cloud.google.com/go/appengine/apiv1/appenginepb"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
)

// repairApplication repairs an existing App Engine application.
func repairApplication(ctx context.Context, w io.Writer, appID string) error {
	name := fmt.Sprintf("apps/%s", appID)

	client, err := appengine.NewApplicationsClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ApplicationsClient: %w", err)
	}
	defer client.Close()

	req := &appenginepb.RepairApplicationRequest{
		Name: name,
	}

	// App Engine rejects concurrent operations with Aborted.
	// Wait and retry if another operation is in progress on the application.
	var op *appengine.RepairApplicationOperation
	for {
		op, err = client.RepairApplication(ctx, req)
		if err == nil {
			break
		}
		if status.Code(err) == codes.Aborted {
			select {
			case <-ctx.Done():
				return fmt.Errorf("repairing application %q: %w", appID, ctx.Err())
			case <-time.After(3 * time.Second):
				continue
			}
		}
		return fmt.Errorf("repairing application %q: %w", appID, err)
	}

	app, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for repair on application %q: %w", appID, err)
	}

	fmt.Fprintf(w, "Repaired application: %s\n", app.GetName())

	return nil
}

// [END appengine_v1_applications_repair_application]