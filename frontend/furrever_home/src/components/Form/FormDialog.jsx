import {
    Card,
    CardBody,
    Dialog,
    Typography
} from "@material-tailwind/react";
import React from "react";

/**
 * Shared Dialog/Card/CardBody/Typography wrapper + submit/close footer that
 * was duplicated identically across every "add/edit pet" style form. Only
 * the title, optional subtitle, and the field inputs (children) differ
 * between forms.
 */
const FormDialog = ({
    title,
    subtitle,
    open,
    onOpenChange,
    onSubmit,
    submitLabel = "Add",
    children,
}) => (
    <Dialog
        size="lg"
        open={open}
        handler={onOpenChange}
        className="bg-transparent shadow-none"
    >
        <Card className="mx-auto w-full max-w-[30rem] ">
            <CardBody className="flex flex-col gap-4">
                <Typography variant="h4" color="blue-gray">
                    {title}
                </Typography>
                {subtitle && (
                    <Typography className="mb-3 font-normal" variant="paragraph" color="gray">
                        {subtitle}
                    </Typography>
                )}

                <form method="POST" onSubmit={onSubmit}>
                    {children}

                    <div className="pt-0 flex gap-4">
                        <button type="submit" className="btn btn-orange">
                            {submitLabel}
                        </button>
                        <button type="button" className="btn btn-orange" onClick={onOpenChange}>
                            Close
                        </button>
                    </div>
                </form>
            </CardBody>
        </Card>
    </Dialog>
);

export default FormDialog;
